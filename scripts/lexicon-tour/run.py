"""Exercise the documented Studio entries through a disposable Lexicon and both Discover clients."""

import json
import os
from pathlib import Path
import re
import secrets
import shutil
import socket
import subprocess
import time

BE = Path(__file__).resolve().parents[2]
STUDIO = BE.parent / "almonium-studio"
LEXICON = BE.parent / "almonium-lexicon"
WORK = BE / "target/lexicon-tour"
LANGS = {
    "English": "en",
    "French": "fr",
    "Italian": "it",
    "Spanish": "es",
    "German": "de",
    "Russian": "ru",
    "Japanese": "ja",
}
PYTHON = STUDIO / ".venv/bin/python"


def run(*args, cwd=BE, **env):
    subprocess.run(args, cwd=cwd, env={**os.environ, **env}, check=True)


def tour():
    doc = (STUDIO / "docs/LEXICON_TOUR.md").read_text()
    rows = []
    for line in doc.splitlines():
        if not re.match(r"^\| \d+ \|", line):
            continue
        _, _, word, lang, features = line.split("|", 4)
        rows.append(
            dict(
                language=LANGS[lang.strip()],
                word=word.strip(),
                features=re.findall(r"\*\*(.*?)\*\*", features),
            )
        )
    keys = [key for row in rows for key in row["features"]]
    if len(rows) != 33 or len(set(keys)) != len(keys) or len(keys) != 112:
        raise ValueError(
            "The Studio tour changed. Review the feature checks before updating the baseline."
        )
    # The tour counts Plur even when mainly includes number. Use a strict example too.
    strict = "a noun used only in the plural"
    next(row for row in rows if row["word"] == "gosse")["features"].remove(strict)
    rows.append(dict(language="en", word="scissors", features=[strict]))
    return rows


def fixtures(rows):
    # Run the actual CLI on the documented words only. Its output Markdown belongs in the
    # build directory. Running on the entire growing corpus can pick a different tour.
    raw = WORK / "raw"
    studio = WORK / "studio"
    (studio / "docs").mkdir(parents=True, exist_ok=True)
    (studio / "lexicon").symlink_to(STUDIO / "lexicon", target_is_directory=True)
    source = STUDIO / "lexicon/out"
    for row in rows:
        if row["word"] == "scissors":
            continue
        lang, word = row["language"], row["word"]
        for f in source.glob(f"*/{lang}/{word}.json"):
            folder = f.parent.parent
            marker = folder / "written-for-the-dictionary"
            if not (folder.name.endswith("-v4") or marker.exists()):
                continue
            for path in (f, f.with_suffix(".meta.json"), marker):
                dest = raw / path.relative_to(source)
                if path.exists() and not dest.exists():
                    dest.parent.mkdir(parents=True, exist_ok=True)
                    dest.symlink_to(path)
    run(
        PYTHON,
        "lexicon/tour.py",
        "--fixture",
        WORK / "entries.json",
        cwd=studio,
        LEXICON_OUT=str(raw),
    )
    entries = json.loads((WORK / "entries.json").read_text())
    clean = WORK / "publish/lexicon-s4"
    for entry in entries:
        path = clean / entry["language"] / (entry["headword"] + ".json")
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(json.dumps(entry, ensure_ascii=False))
    for word in ["be", "alright", "scissors"]:
        shutil.copyfile(
            source / "lexicon-s4/en" / (word + ".json"), clean / "en" / (word + ".json")
        )
    (WORK / "rows.json").write_text(json.dumps(rows, ensure_ascii=False))
    if (studio / "docs/LEXICON_TOUR.md").read_text() != (
        STUDIO / "docs/LEXICON_TOUR.md"
    ).read_text():
        raise ValueError(
            "Studio evidence changed. Regenerate and review its tour first."
        )


def free_port():
    with socket.socket() as sock:
        sock.bind(("127.0.0.1", 0))
        return sock.getsockname()[1]


def wait_for(check, process=None):
    for _ in range(120):
        if process and process.poll() is not None:
            raise RuntimeError("Check target/lexicon-tour/lexicon.log")
        if check():
            return
        time.sleep(1)
    raise TimeoutError("Scratch dictionary took too long to start")


def backend():
    run("./mvnw", "-Dmaven.test.skip=true", "package", cwd=LEXICON)
    name = "tour-" + secrets.token_hex(6)
    port = free_port()
    secret = secrets.token_hex(32)
    run(
        "docker",
        "run",
        "--rm",
        "-d",
        "--name",
        name,
        "--tmpfs",
        "/var/lib/postgresql/data",
        "-e",
        "POSTGRES_PASSWORD=tour",
        "-p",
        "127.0.0.1::5432",
        "postgres:16",
    )
    try:
        db_port = (
            subprocess.check_output(["docker", "port", name, "5432/tcp"], text=True)
            .strip()
            .split(":")[-1]
        )
        wait_for(
            lambda: (
                subprocess.call(
                    [
                        "docker",
                        "exec",
                        name,
                        "pg_isready",
                        "-h",
                        "127.0.0.1",
                        "-U",
                        "postgres",
                    ],
                    stdout=subprocess.DEVNULL,
                )
                == 0
            )
        )
        (jar,) = (LEXICON / "target").glob("*.jar")
        env = dict(
            PATH=os.environ["PATH"],
            HOME=os.environ["HOME"],
            DB_HOST="127.0.0.1",
            DB_PORT=db_port,
            DB_NAME="postgres",
            DB_USERNAME="postgres",
            DB_PASSWORD="tour",
            LOCAL_PORT=str(port),
            LEXICON_PUBLISHER_SECRET=secret,
        )
        with (WORK / "lexicon.log").open("w") as log:
            server = subprocess.Popen(
                ["java", "-jar", jar, "--server.address=127.0.0.1"],
                cwd=WORK,
                env=env,
                stdout=log,
                stderr=subprocess.STDOUT,
            )
            try:

                def ready():
                    with socket.socket() as sock:
                        return sock.connect_ex(("127.0.0.1", port)) == 0

                wait_for(ready, server)
                run(
                    PYTHON,
                    "lexicon/publish_entries.py",
                    "--backend",
                    f"http://127.0.0.1:{port}/v1",
                    "--langs",
                    ",".join(LANGS.values()),
                    cwd=STUDIO,
                    LEXICON_OUT=str(WORK / "publish"),
                    ALMONIUM_STUDIO_PUBLISHER_SECRET=secret,
                )
                run(
                    "./mvnw",
                    "-Dtest=DiscoverTourTest",
                    "test",
                    TOUR_PORT=str(port),
                    TOUR_SECRET=secret,
                )
            finally:
                server.terminate()
                server.wait(timeout=60)
    finally:
        run("docker", "stop", "-t", "2", name)


def field(obj, path):
    for key in path.split("."):
        obj = obj[int(key)] if isinstance(obj, list) else obj[key]
    return obj


def matches(scope, expected, actual):
    text = " ".join(actual.split())
    if scope == "title":
        return text == expected
    if expected.startswith("!"):
        return expected[1:] not in text
    for snippet in expected.split(">"):
        _, found, text = text.partition(snippet)
        if not found:
            return False
    return True


def check(rows):
    cases = [
        json.loads(line)
        for line in Path(__file__).with_name("checks.jsonl").read_text().splitlines()
    ]
    expected = [(row["word"], name) for row in rows for name in row["features"]]
    if [(c["word"], c["feature"]) for c in cases] != expected:
        raise ValueError(
            "Feature checks must match the Studio tour in order, once each."
        )
    sheets, web, mobile = [
        json.loads((WORK / (name + ".json")).read_text())
        for name in ("sheets", "web", "mobile")
    ]
    report = [
        "# Discover coverage of the Studio Lexicon Tour",
        "",
        "Run `python3 scripts/lexicon-tour/run.py` from the backend. See [setup and scope](LEXICON.md#tour-verification).",
        "",
        "Studio reproduced the tour from 33 entries in seven languages. The API column checks fields after publication to a scratch dictionary and lookup through MockMvc. Web checks Chromium. Mobile checks the React Native lookup screen with simulated native controls. Both replay the API responses in the English UI.",
        "",
        "The tour marks *gosse* as plural only, but its grammar qualifies that as usually plural. We check that qualifier on *gosse* and use a 34th lookup, *scissors*, for the strict rule.",
        "",
        "| # | Lookup | Studio feature | API | Web | Mobile |",
        "|---:|---|---|---|---|---|",
    ]
    failures = []
    index = 0
    for row, result, browser, native in zip(rows, sheets, web, mobile, strict=True):
        word = row["word"]
        sheet = result["sheet"]
        if (
            any(item["entry"] != word for item in [sheet, browser, native])
            or sheet["language"].lower() != row["language"]
        ):
            raise ValueError(f"Wrong results for {word}")
        for feature in row["features"]:
            case = cases[index]
            index += 1
            if not case["api"] or not case["ui"]:
                raise ValueError(f"Missing checks for {feature}")
            verdicts = []
            for name, obj in [("API", sheet), ("Web", browser), ("Mobile", native)]:
                before = len(failures)
                api = name == "API"
                checks = case["api"].items() if api else case["ui"] + case.get(name, [])
                for path, wanted in checks:
                    try:
                        actual = field(obj, path)
                        passed = (
                            actual == wanted if api else matches(path, wanted, actual)
                        )
                        if passed:
                            continue
                    except (KeyError, IndexError, TypeError):
                        actual = "<missing>"
                    failures.append(
                        f"{index} {word} {name} {path}: expected {wanted!r}, got {str(actual)[:400]!r}"
                    )
                verdicts.append("Pass" if before == len(failures) else "FAIL")
            report.append(f"| {index} | {word} | {feature} | {' | '.join(verdicts)} |")
    (WORK / "coverage.md").write_text("\n".join(report) + "\n")
    if failures:
        raise SystemExit("\n".join(failures))
    print(f"{index} features passed on API, web and mobile.")


if __name__ == "__main__":
    rows = tour()
    if WORK.exists():
        shutil.rmtree(WORK)
    fixtures(rows)
    backend()
    run("node", "scripts/discover-tour.mjs", WORK, cwd=BE.parent / "almonium-fe")
    run(
        "npx",
        "vitest",
        "run",
        "src/discover-tour.test.tsx",
        cwd=BE.parent / "almonium-mobile",
        TOUR_DIR=str(WORK),
    )
    check(rows)
