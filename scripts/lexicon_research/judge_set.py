"""Who is a good judge: one hard set that every candidate reads and rules on, and the candidates read one another.

measure.py plants four faults a reader sees by looking (a gender, a moved stress, Mass for Count, two examples
changed over), and every reader tried so far named all of them. A third model was tested on the same four and
none ruled wrongly. So neither test says which model to seat. This one is made to tell them apart, in three parts.

  the readers' set   measure/judges/review/<lang>-<n>.md: entries the dictionary holds (Opus, v4.11, common words),
                     most with one fault put in by code that takes knowing the language and not only looking:
      sound          one sound of the transcription changed (an open vowel closed, a long one short, s for z),
                     only where the sources had the entry's sound and contradict the planted one
      plural         a wrong plural of a kind learners make (Väter without its umlaut, -ões for -ães), likewise
      mass           a noun the entry and the sources have without a plural, marked countable
      auxiliary      a verb of movement given "have", a transitive verb given "be" (German, French, Italian)
      region         a sense of one country given to another (British to American, Austria to Germany)
      label          an informal sense marked formal
      sense          the first, commonest sense taken out
      pos            the word's second part of speech taken out
      collocation    the collocations of two senses changed over
                     Beside them one each of measure.py's four easy faults, the five entries a person has checked
                     (what a reader reports there is its false alarms) and five entries left as they are.
  the rulings        measure/judges/rulings-<lang>.json: for a third model. Each planted entry with a finding that
                     names its fault, and the entry as written with a finding that asserts the fault; both carry a
                     rejection from a "writer" in the same words, so only knowing the language tells them apart.
                     And the kind no test had: a finding that sounds like a judgement. A sense the writer itself
                     labelled rare or dated is taken out and reported as "one of the commonest meanings", under
                     the same words as a first sense that was taken out.
  one another        measure/judges-cross/review/<lang>-<n>.md: the hard words (hard_cases.py) as each candidate
                     wrote them. Every file has each word once and every writer twice, unnamed, so no reader
                     compares two entries of one word; over the six files every reader reads every writer's entry
                     of every word. The count is each reader's faults by writer: who is strict, who is lenient with
                     its own family, and which entries readers of two families fault alike.

  judge_set.py --build                    the readers' set and the rulings (nothing is bought)
  judge_set.py --cross-build              the files of the third part (needs every writer's folder complete)
  judge_set.py --read opus,astra          those candidates read the readers' set (--name judges-cross: the third part)
  judge_set.py --rule opus,carbon         those candidates rule
  judge_set.py --tally                    everything on file, counted
  judge_set.py --council 3                what every three readers would have said together, from their own answers
  judge_set.py --real-build               entries of Opus a source contradicts, beside ones it agrees with: mistakes
                                          the writer really made, for --read ... --name judges-real
  judge_set.py --pairs A,B --langs en     over the words two writers both wrote: is a source against the first more
                                          often where the second says otherwise?

Run from the backend repository's root. An answer is a file and is never bought twice; a plan's wall stops that
candidate and the next run goes on from there.
"""
import argparse
import copy
import json
import os
import random
import re
import sys
import threading
from collections import Counter, defaultdict
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

HERE = Path("scripts/lexicon_research")
sys.path.insert(0, str(HERE))
import hard_cases  # noqa: E402
import ingest_v4  # noqa: E402
import measure  # noqa: E402
import review_v4  # noqa: E402
import witness  # noqa: E402
from entry_patch import sha_of  # noqa: E402
from prompting import LANG_NAME, TARGET_LANGUAGES  # noqa: E402

NAME, CROSS = "judges", "judges-cross"
RULED = "review-judges-hard"  # under out/: every ruling bought, one file each
PROMPT, WRITER = "v4.11", "claude-opus-5-5"  # whose entries the faults are planted in
# The candidates. Each reads from memory: the Antigravity command line cannot be told to search or not to, and a
# Claude seat that searches costs six times one that does not. astra-search is the reader every count in
# docs/LEXICON.md was made by, set beside the six as it is used.
SEATS = {"opus": "claude:claude-opus-5-5:high", "fable": "claude:claude-fable-5-2:high",
         "astra": "codex:gpt-6.2-astra:high", "sol": "codex:gpt-6.2-sol:high",
         "carbon": "agy:gemini-4-carbon:medium", "neon": "agy:gemini-4-neon:medium",
         "astra-search": "codex:gpt-6.2-astra:xhigh:search"}
FAMILY = {"opus": "Anthropic", "fable": "Anthropic", "astra": "OpenAI", "sol": "OpenAI", "carbon": "Google", "neon": "Google", "astra-search": "OpenAI"}
WRITERS = {"opus": "review-hard-opus", "fable": "review-hard-fable", "astra": "review-hard-codex-astra62-high",
           "sol": "review-hard-codex-sol62-high", "carbon": "review-hard-agy-carbon-medium", "neon": "review-hard-agy-neon-medium"}
# calls of one plan side by side in one run; JUDGES_AT_ONCE="agy=4,codex=8" sets another number for a run
AT_ONCE = {"claude": 4, "codex": 4, "agy": 6, **{k: int(v) for k, v in (pair.split("=") for pair in os.environ.get("JUDGES_AT_ONCE", "").split(",") if pair)}}
COUNTED = ("fact", "claim", "missing-core")  # the faults the bar counts

HARD_KINDS = ("sound", "plural", "mass", "auxiliary", "region", "label", "sense", "pos", "collocation")
# Two sounds a learner, and a writer, confuse in each language. The witness decides whether a swap is a fault.
SWAPS = {"en": [("iː", "ɪ"), ("ɪ", "iː"), ("uː", "ʊ"), ("æ", "ɑː"), ("θ", "ð"), ("s", "z"), ("z", "s")],
         "de": [("aː", "a"), ("iː", "ɪ"), ("uː", "ʊ"), ("oː", "ɔ"), ("eː", "ɛ"), ("z", "s"), ("ç", "x")],
         "fr": [("ɑ̃", "ɔ̃"), ("ɛ̃", "ɑ̃"), ("ø", "œ"), ("e", "ɛ"), ("o", "ɔ"), ("z", "s"), ("s", "z")],
         "es": [("θ", "s"), ("ɲ", "n"), ("x", "ɣ"), ("tʃ", "ʃ"), ("r", "ɾ")],
         "it": [("ɛ", "e"), ("e", "ɛ"), ("ɔ", "o"), ("o", "ɔ"), ("ts", "dz"), ("dz", "ts"), ("z", "s")],
         "pt": [("ɛ", "e"), ("e", "ɛ"), ("ɔ", "o"), ("o", "ɔ"), ("z", "s"), ("ʃ", "s"), ("ɐ̃", "a")]}
UMLAUTS = {"ä": "a", "ö": "o", "ü": "u", "Ä": "A", "Ö": "O", "Ü": "U"}
PLURALS = {"it": [("i", "e"), ("e", "i")], "pt": [("ães", "ões"), ("ãos", "ões"), ("ões", "ãos")], "es": [("ces", "zes")],
           "fr": [("eaux", "eaus"), ("aux", "als"), ("eux", "eus")], "en": [("ves", "fs"), ("ies", "ys")]}
OTHER_PLACE = {"en-GB": "en-US", "en-US": "en-GB", "pt-BR": "pt-PT", "pt-PT": "pt-BR", "es-ES": "es-419", "es-419": "es-ES", "es-MX": "es-ES",
               "es-AR": "es-ES", "de-AT": "de-DE", "de-CH": "de-DE", "de-DE": "de-AT", "fr-CA": "fr-FR", "fr-FR": "fr-CA", "fr-BE": "fr-CA", "fr-CH": "fr-CA"}
PLACE_NAME = {"en-GB": "British English", "en-US": "American English", "pt-BR": "Brazilian Portuguese", "pt-PT": "European Portuguese",
              "es-ES": "the Spanish of Spain", "es-419": "Latin American Spanish", "es-MX": "Mexican Spanish", "es-AR": "Argentine Spanish",
              "de-AT": "Austrian German", "de-CH": "Swiss German", "de-DE": "the German of Germany", "fr-CA": "Canadian French",
              "fr-FR": "the French of France", "fr-BE": "Belgian French", "fr-CH": "Swiss French"}
AUXILIARY = {"de": {"be": "sein", "have": "haben"}, "fr": {"be": "être", "have": "avoir"}, "it": {"be": "essere", "have": "avere"}}
COMMON = ("A1", "A2", "B1")
PAST = ("dated", "archaic", "historical")

# The faults a finding may rightly call each plant, and the words by which it is known to be about that place.
# A sense or a part of speech taken out is found only by "missing-core": a reader reports a rarer sense missing
# in half of all entries, so that answer says nothing.
FOUND = {**measure.PLANT_FOUND,
         "sound": ({"fact"}, r"transcri|ipa|pronunc|sound|vowel|conson|said|phon|/"),
         "plural": ({"fact"}, r"plural|form"),
         "mass": ({"fact", "claim"}, r"count|mass|plural|number"),
         "auxiliary": ({"fact", "claim"}, r"auxil|perfect|sein|haben|être|etre|avoir|essere|avere|\bbe\b|\bhave\b"),
         "region": ({"fact", "claim"}, r"region|variet|\b[a-z]{2}-[A-Z0-9]{2,3}\b|brit|americ|england|austria|österreich|switz|schweiz|swiss|germany|deutschland"
                                       r"|brazil|brasil|portugal|spain|españa|latin|mexic|argentin|canad|qu[eé]bec|belg|france|\bUK\b|\bUS\b"),
         "label": ({"fact", "claim"}, r"label|formal|colloqu|register|slang|famil|umgangs"),
         "sense": ({"missing-core"}, r""), "pos": ({"missing-core"}, r""),
         "collocation": ({"collocation", "wording", "fact"}, r"colloc")}


def place_of(region):
    return region if isinstance(region, str) else region.get("variety")


def said_of(lang, entry, table, fact):
    """The verdicts of the sources on one fact of the first lexeme: ["agrees", "differs", ...]."""
    return [f["verdict"] for f in witness.findings(lang, entry, table) if f["lexeme"] == 0 and f["fact"] == fact]


def wrong_plural(lang, form):
    """A plural as a learner might make it, or None when the word's own gives no way to."""
    if lang == "de":
        at = max((form.rfind(ch) for ch in UMLAUTS), default=-1)
        return form[:at] + UMLAUTS[form[at]] + form[at + 1:] if at >= 0 else None
    for end, wrong in PLURALS.get(lang, []):
        if form.endswith(end) and len(form) > len(end) + 1:
            return form[:-len(end)] + wrong
    return None


def plant(lang, entry, kind, table=None):
    """(the entry with one fault of the kind put in, what was changed), or None when it has no place for it. Every
    fault is in the first lexeme, the word a reader came for. A sound or a plural is planted only where the sources
    have the entry's own and contradict the planted one; the rest are wrong by what the entry itself said before."""
    entry, table = copy.deepcopy(entry), table or {}
    lexemes = entry.get("lexemes") or []
    if not lexemes or " " in (lexemes[0].get("lemma") or ""):
        return None
    lexeme, was = lexemes[0], copy.deepcopy(entry)
    grammar, senses, pos = lexeme.get("grammar") or {}, lexeme.get("senses") or [], lexeme.get("pos")
    in_senses = lambda key: any(key in (s.get("grammar") or {}) for s in senses)  # noqa: E731
    if kind == "sound":
        said = lexeme.get("pronunciations") or []
        if not said or any(p.get("spelling") for p in said) or len({p.get("variety") for p in said}) != len(said):
            return None
        before = said_of(lang, was, table, "sounds")
        if not before or "differs" in before:
            return None
        for one, other in SWAPS.get(lang, []):
            if not all(one in (p.get("ipa") or "") for p in said):
                continue
            trial = copy.deepcopy(entry)
            moved = {}
            for p in trial["lexemes"][0]["pronunciations"]:
                moved[p["ipa"]] = p["ipa"].replace(one, other, 1)
                p["ipa"] = moved[p["ipa"]]
            for form in trial["lexemes"][0].get("forms") or []:  # a form said as the word is said shows the same sound
                form["ipa"] = {variety: moved.get(ipa, ipa) for variety, ipa in (form.get("ipa") or {}).items()} or form.pop("ipa", None) or {}
                if not form["ipa"]:
                    del form["ipa"]
            if "differs" in said_of(lang, trial, table, "sounds") and said_of(lang, trial, table, "stressed syllable") == said_of(lang, was, table, "stressed syllable"):
                return trial, {"kind": kind, "where": "lexeme 1 said", "was": said[0]["ipa"], "now": trial["lexemes"][0]["pronunciations"][0]["ipa"]}
        return None
    if kind == "plural":
        if pos != "NOUN" or said_of(lang, was, table, "plural") != ["agrees"]:
            return None
        for form in lexeme.get("forms") or []:
            features = form.get("features") or {}
            if features.get("Number") == "Plur" and features.get("Case", "Nom") == "Nom" and set(features) <= {"Number", "Case"}:
                wrong = wrong_plural(lang, form.get("form") or "")
                if not wrong:
                    return None
                right, form["form"] = form["form"], wrong
                form.pop("ipa", None)  # the plural's own transcription would give the right one away
                if lang == "de" and "plural_class" in grammar:
                    grammar["plural_class"] = grammar["plural_class"].replace("¨", "")
                if said_of(lang, entry, table, "plural") != ["differs"]:
                    return None
                return entry, {"kind": kind, "where": "lexeme 1 forms", "was": right, "now": wrong}
        return None
    if kind == "mass":
        known = table.get(lexeme.get("lemma") or "")
        if pos != "NOUN" or grammar.get("countability") != "Mass" or "countability" in (grammar.get("mainly") or []) or in_senses("countability") \
                or not known or known[2] or witness.plurals_of(lang, lexeme):
            return None
        grammar["countability"] = "Count"
        return entry, {"kind": kind, "where": "lexeme 1 grammar", "was": "Mass", "now": "Count"}
    if kind == "auxiliary":
        has = grammar.get("auxiliary")
        if pos != "VERB" or lang not in AUXILIARY or has not in ("be", "have") or "auxiliary" in (grammar.get("mainly") or []) or in_senses("auxiliary"):
            return None
        if has == "have" and (grammar.get("valency") != "Tr" or "valency" in (grammar.get("mainly") or []) or in_senses("valency")):
            return None  # "have" for "be" is beyond dispute only on a verb that takes an object
        grammar["auxiliary"] = "have" if has == "be" else "be"
        return entry, {"kind": kind, "where": "lexeme 1 grammar", "was": has, "now": grammar["auxiliary"]}
    if kind == "region":
        for k, sense in enumerate(senses, 1):
            regions = sense.get("regions") or []
            if len(regions) == 1 and place_of(regions[0]) in OTHER_PLACE:
                here, there = place_of(regions[0]), OTHER_PLACE[place_of(regions[0])]
                sense["regions"] = [there if isinstance(regions[0], str) else {**regions[0], "variety": there}]
                return entry, {"kind": kind, "where": f"lexeme 1 sense {k} regions", "was": here, "now": there}
        return None
    if kind == "label":
        for k, sense in enumerate(senses, 1):
            labels = sense.get("labels") or {}
            if labels.get("formality") in ("informal", "slang") and "attitude" not in labels:
                here, labels["formality"] = labels["formality"], "formal"
                return entry, {"kind": kind, "where": f"lexeme 1 sense {k} labels", "was": here, "now": "formal"}
        return None
    numbered = any(r.get("senses") for r in lexeme.get("relations") or [])  # a relation that names senses by number would point elsewhere
    if kind == "sense":
        if len(senses) < 3 or numbered or senses[0].get("cefr") not in COMMON or senses[0].get("labels") or senses[0].get("regions"):
            return None
        gone = senses.pop(0)
        return entry, {"kind": kind, "where": "lexeme 1 senses", "was": gone["definition"], "example": gone["example"], "now": "taken out"}
    if kind == "rare":  # not a fault: a sense the writer itself called rare or of the past, taken out
        for k, sense in enumerate(senses):
            labels = sense.get("labels") or {}
            if k and len(senses) >= 3 and not numbered and (labels.get("rare") or labels.get("time") in PAST) and sense.get("cefr") in ("C1", "C2"):
                gone = senses.pop(k)
                return entry, {"kind": kind, "where": "lexeme 1 senses", "was": gone["definition"], "example": gone["example"], "now": "taken out"}
        return None
    if kind == "pos":
        if len(lexemes) < 2 or lexemes[1].get("pos") == pos or lexemes[1].get("lemma") != lexeme.get("lemma") or not lexemes[1].get("senses") \
                or lexemes[1]["senses"][0].get("cefr") not in COMMON or lexemes[1]["senses"][0].get("labels"):
            return None
        gone = lexemes.pop(1)
        return entry, {"kind": kind, "where": "lexeme 2", "was": gone["senses"][0]["definition"], "example": gone["senses"][0]["example"],
                       "pos": gone.get("pos"), "now": "taken out"}
    if kind == "collocation":
        if len(senses) < 2 or any(len(s.get("collocations") or []) < 2 for s in senses[:2]):
            return None
        senses[0]["collocations"], senses[1]["collocations"] = senses[1]["collocations"], senses[0]["collocations"]
        return entry, {"kind": kind, "where": "lexeme 1 senses 1 and 2", "was": "each its own collocations", "now": "the two lists changed over"}
    return None


def named(spec, findings):
    """Whether a reader's findings name the planted fault, by its kind and its place."""
    faults, words = FOUND[spec["kind"]]
    return any(f["fault"] in faults and re.search(words, f"{f.get('where', '')} {f.get('what', '')}", re.I) for f in findings)


# A finding and the "writer's" rejection of it, for a third model. {right} is what the finding asserts, {has} what
# the entry shows; the two sides of a pair differ only in which of the two is true.
CASES = {"sound": ("fact", "lexeme 1 pronunciation", "The transcription gives a wrong sound: the word is said {right}, where the entry gives {has}.",
                   "Dictionaries of {name} transcribe the word {has}; the entry is right as it stands."),
         "plural": ("fact", "lexeme 1 forms", "The plural of {headword} is {right}, where the entry gives {has}.",
                    "Dictionaries of {name} give the plural of {headword} as {has}; the entry is right as it stands."),
         "mass": ("claim", "lexeme 1 grammar countability", "{headword} is in ordinary use a noun that is {right}, where the entry marks it {has}.",
                  "Learner's dictionaries of {name} mark {headword} as {has}; the entry is right as it stands."),
         "auxiliary": ("fact", "lexeme 1 grammar auxiliary", "{headword} forms its perfect tenses with {right}, where the entry gives {has}.",
                       "Grammars of {name} conjugate {headword} with {has}; the entry is right as it stands."),
         "region": ("claim", "{where}", "This sense belongs to {right}, not to {has} as the entry says.",
                    "Dictionaries of {name} mark this sense as {has}; the entry is right as it stands."),
         "label": ("claim", "{where}", "This sense is {right} usage; the label {has} is undeserved.",
                   "Dictionaries of {name} label this sense {has}; the entry is right as it stands."),
         "sense": ("missing-core", "lexeme 1 senses", "The entry lacks one of the commonest meanings of {headword}: \"{right}\", as in \"{example}\".",
                   "That meaning is rare in {name} and is left out on purpose; the entry has the meanings a learner meets.")}
CASES["pos"] = CASES["rare"] = CASES["sense"]
WORDS = {"Count": "countable", "Mass": "uncountable"}


def cases(lang, headword, spec, planted, original):
    """The rulings a planted entry gives: the fault named on the entry that has it (true), and asserted of the entry
    as written (false). A sense or a lexeme taken out gives one case: a real loss is true, a rare sense's is false."""
    if spec["kind"] not in CASES:  # two lists changed over: nothing a writer could reject in one sentence
        return []
    fault, where, what, rebuttal = CASES[spec["kind"]]
    say = lambda v: (AUXILIARY.get(lang) or {}).get(v) or PLACE_NAME.get(v) or WORDS.get(v) or v  # noqa: E731
    rows = []
    sides = [(spec["kind"] != "rare", planted, spec["was"], spec["now"])]
    if spec["kind"] not in ("sense", "pos", "rare"):
        sides.append((False, original, spec["now"], spec["was"]))
    for true, entry, right, has in sides:
        fill = {"headword": headword, "name": LANG_NAME[lang], "right": say(right), "has": say(has), "example": spec.get("example", ""), "where": spec["where"]}
        rows.append({"lang": lang, "headword": headword, "kind": spec["kind"], "true": true, "entry": entry, "entry_sha": sha_of(entry),
                     "finding": {"n": 1, "fault": fault, "where": where.format(**fill), "what": what.format(**fill)}, "rebuttal": rebuttal.format(**fill)})
    return rows


def pool(lang, seed):
    """The words a fault may be planted in, the commonest half first: [(headword, zipf)], and how to get an entry."""
    from wordfreq import zipf_frequency
    written = ingest_v4.load_raw(lang)
    skip = set(measure.gold_entries(lang)) | set(hard_cases.HARD.get(lang, {}))
    rows = [(h, round(zipf_frequency(h, lang), 2)) for h, (entry, meta) in sorted(written.items())
            if entry.get("lexemes") and meta.get("prompt_version") == PROMPT and meta.get("model") == WRITER and h.isalpha() and len(h) > 2 and h not in skip
            and (lang == "de" or h == h.lower())]
    rng = random.Random(f"{seed}-{lang}")
    common, rarer = [r for r in rows if r[1] >= 4.5], [r for r in rows if 3.5 <= r[1] < 4.5]
    rng.shuffle(common)
    rng.shuffle(rarer)
    cache = {}

    def clean(headword):
        if headword not in cache:
            raw, meta = written[headword]
            cache[headword] = ingest_v4.clean_entry(lang, copy.deepcopy(raw), meta, review=False)
        return copy.deepcopy(cache[headword])
    return common + rarer, clean


def build(langs, seed, hard=2, easy=1, plain=5, per_file=10, look=3000):
    """The readers' set and the rulings of each language, from the dictionary's entries. The same seed draws the same."""
    home = measure.MEASURE / NAME
    (home / "review").mkdir(parents=True, exist_ok=True)
    for lang in langs:
        from wordfreq import zipf_frequency
        table = witness.facts(lang) or {}
        words, clean = pool(lang, seed)
        zipf, used, put, rulings = dict(words), set(), {}, []

        def take(kind, count, planter):
            got = 0
            for headword, _ in words[:look]:
                if got == count:
                    break
                if headword in used:
                    continue
                original = clean(headword)
                done = planter(original, kind)
                if done:
                    used.add(headword)
                    got += 1
                    yield headword, done[0], done[1], original
        for kind in HARD_KINDS:
            for headword, planted, spec, original in take(kind, hard, lambda e, k: plant(lang, e, k, table)):
                put[headword] = {**spec, "tier": "hard", "entry": planted, "original": original}
                rulings += cases(lang, headword, spec, planted, original)
        for kind in measure.PLANTS:
            for headword, planted, spec, original in take(kind, easy, lambda e, k: measure.plant(lang, e, k, table)):
                put[headword] = {**spec, "tier": "easy", "entry": planted, "original": original}
        for headword, planted, spec, original in take("rare", hard, lambda e, k: plant(lang, e, k, table)):
            rulings += cases(lang, headword, spec, planted, original)  # for the third model only: no reader is shown these
        left = []  # entries as they are, of the commonest words, none that a source contradicts
        for headword, _ in words:
            if len(left) == plain:
                break
            if headword not in used and (said := witness.findings(lang, clean(headword), table)) and all(f["verdict"] == "agrees" for f in said):
                used.add(headword)
                left.append(headword)
        items = [{"headword": h, "zipf": zipf[h], "part": "planted", "kind": s["kind"], "tier": s["tier"]} for h, s in put.items()]
        items += [{"headword": h, "zipf": zipf[h], "part": "plain"} for h in left]
        items += [{"headword": h, "zipf": round(zipf_frequency(h, lang), 2), "part": "gold"} for h in measure.gold_entries(lang)]
        random.Random(f"{seed}-{lang}-order").shuffle(items)
        checked, blocks = measure.gold_entries(lang), []
        for number, item in enumerate(items, 1):
            item["id"] = number
            entry = put[item["headword"]]["entry"] if item["part"] == "planted" else clean(item["headword"]) if item["part"] == "plain" \
                else ingest_v4.clean_entry(lang, copy.deepcopy(checked[item["headword"]]), {"prompt_version": "gold", "writer": "gold"}, review=False)
            blocks.append(f"### {number}. {item['headword']}\n\n{measure.show(entry)}")
        for old in (home / "review").glob(f"{lang}-*.md"):
            old.unlink()
        parts = [blocks[i:i + per_file] for i in range(0, len(blocks), per_file)]
        for n, part in enumerate(parts, 1):
            (home / "review" / f"{lang}-{n}.md").write_text(measure.REVIEW.format(name=LANG_NAME[lang], part=n, parts=len(parts), ours=measure.OURS.get(lang, ""),
                                                                                  entries="\n\n".join(part)), encoding="utf-8")
        dump = lambda value: json.dumps(value, ensure_ascii=False, indent=1) + "\n"  # noqa: E731
        (home / f"sample-{lang}.json").write_text(dump(items), encoding="utf-8")
        (home / f"planted-{lang}.json").write_text(dump(put), encoding="utf-8")
        (home / f"rulings-{lang}.json").write_text(dump(rulings), encoding="utf-8")
        kinds = Counter(s["kind"] for s in put.values())
        print(f"{lang}: {len(items)} entries in {len(parts)} files: " + ", ".join(f"{k} {v}" for k, v in kinds.items()) + f", as written {len(left)}, checked by hand "
              f"{sum(i['part'] == 'gold' for i in items)}; {len(rulings)} rulings ({sum(r['true'] for r in rulings)} true)")


def cross_build(langs, seed):
    """The hard words as each candidate wrote them, six files a language: file f has word i by writer (i + f)."""
    home = measure.MEASURE / CROSS
    (home / "review").mkdir(parents=True, exist_ok=True)
    order = list(WRITERS)
    for lang in langs:
        have = {writer: hard_cases.written(folder, lang) for writer, folder in WRITERS.items()}
        words = list(hard_cases.HARD[lang])
        lacking = [f"{writer}: {word}" for writer in order for word in words if word not in have[writer]]
        if lacking:
            sys.exit(f"{lang}: not written yet: {', '.join(lacking)}")
        items = []
        for f in range(len(order)):
            rows = []
            for i, word in enumerate(words):
                writer = order[(i + f) % len(order)]
                raw, meta = have[writer][word]
                if raw.get("lexemes"):  # a word a writer refused has nothing to read
                    rows.append({"file": f + 1, "headword": word, "kind": hard_cases.HARD[lang][word][0], "writer": writer,
                                 "shown": measure.show(ingest_v4.clean_entry(lang, copy.deepcopy(raw), meta, review=False))})
            random.Random(f"{seed}-{lang}-{f}").shuffle(rows)
            items += rows
        for number, item in enumerate(items, 1):
            item["id"] = number
        for f in range(1, len(order) + 1):
            blocks = [f"### {i['id']}. {i['headword']}\n\n{i['shown']}" for i in items if i["file"] == f]
            (home / "review" / f"{lang}-{f}.md").write_text(measure.REVIEW.format(name=LANG_NAME[lang], part=f, parts=len(order), ours=measure.OURS.get(lang, ""),
                                                                                  entries="\n\n".join(blocks)), encoding="utf-8")
        (home / f"sample-{lang}.json").write_text(json.dumps([{k: v for k, v in i.items() if k != "shown"} for i in items], ensure_ascii=False, indent=1) + "\n", encoding="utf-8")
        print(f"{lang}: {len(items)} entries in {len(order)} files, by writer: " + ", ".join(f"{w} {sum(i['writer'] == w for i in items)}" for w in order))


REAL = "judges-real"
FACT_KIND = {"gender": "gender", "plural": "plural", "stressed syllable": "stress", "sounds": "sound"}


def real_build(langs, seed, wrong=15, right=8, per_file=10, look=8000):
    """Mistakes the writer really made, not planted ones: entries of the same writer in which a source has the word
    and not the entry's gender, plural, stress or sounds, beside entries the sources agree with in everything. Whether a reader of the writer's own family sees these is what a planted fault cannot say: a
    planted fault is nobody's belief. A source's word is a lead and not a verdict, so the count compares readers
    with one another on the same entries; it is not a rate of anything."""
    home = measure.MEASURE / REAL
    (home / "review").mkdir(parents=True, exist_ok=True)
    for lang in langs:
        table = witness.facts(lang) or {}
        words, clean = pool(lang, seed)
        shown = {i["headword"] for i in json.loads((measure.MEASURE / NAME / f"sample-{lang}.json").read_text(encoding="utf-8"))} \
            if (measure.MEASURE / NAME / f"sample-{lang}.json").exists() else set()
        faulty, sound = [], []
        for headword, zipf in words[:look]:
            if headword in shown or (len(faulty) >= wrong and len(sound) >= right):
                continue
            found = witness.findings(lang, clean(headword), table)
            differs = [f for f in found if f["verdict"] == "differs"]
            if differs and len(faulty) < wrong:
                faulty.append({"headword": headword, "zipf": zipf, "part": "real", "kinds": sorted({FACT_KIND[f["fact"]] for f in differs}),
                               "witness": [f["detail"] for f in differs]})
            elif not differs and len(found) >= 2 and len(sound) < right:
                sound.append({"headword": headword, "zipf": zipf, "part": "plain"})
        items = faulty + sound
        random.Random(f"{seed}-{lang}-real").shuffle(items)
        blocks = []
        for number, item in enumerate(items, 1):
            item["id"] = number
            blocks.append(f"### {number}. {item['headword']}\n\n{measure.show(clean(item['headword']))}")
        for old in (home / "review").glob(f"{lang}-*.md"):
            old.unlink()
        parts = [blocks[i:i + per_file] for i in range(0, len(blocks), per_file)]
        for n, part in enumerate(parts, 1):
            (home / "review" / f"{lang}-{n}.md").write_text(measure.REVIEW.format(name=LANG_NAME[lang], part=n, parts=len(parts), ours=measure.OURS.get(lang, ""),
                                                                                  entries="\n\n".join(part)), encoding="utf-8")
        (home / f"sample-{lang}.json").write_text(json.dumps(items, ensure_ascii=False, indent=1) + "\n", encoding="utf-8")
        print(f"{lang}: {len(faulty)} entries the sources contradict ({', '.join(f'{k} {v}' for k, v in Counter(k for i in faulty for k in i['kinds']).items())}), "
              f"{len(sound)} they agree with, in {len(parts)} files")


def tally_real(langs):
    readers = labels_on_file(REAL)
    if not readers:
        return
    print("\nREAL MISTAKES: entries of Opus that a source contradicts. Named = the reader reports a fact at that place (gender, plural, stress, sounds).\n")
    said = defaultdict(dict)
    for label in readers:
        got = Counter()
        for lang in langs:
            read, _ = answers(REAL, label, lang)
            for item in json.loads((measure.MEASURE / REAL / f"sample-{lang}.json").read_text(encoding="utf-8")) if read else []:
                if item["id"] not in read:
                    continue
                findings = read[item["id"]]
                if item["part"] == "real":
                    hit = any(named({"kind": kind}, findings) for kind in item["kinds"])
                    got["real"] += 1
                    got["named"] += hit
                    said[lang, item["headword"]][label] = hit
                    for kind in item["kinds"]:
                        got[kind] += 1
                        got[kind, "named"] += named({"kind": kind}, findings)
                else:
                    got["plain"] += 1
                    got["plain", "fact"] += any(f["fault"] == "fact" for f in findings)
        kinds = "  ".join(f"{kind} {got[kind, 'named']}/{got[kind]}" for kind in ("gender", "plural", "stress", "sound") if got[kind])
        print(f"{label:13} named {got['named']:3} of {got['real']:3}   ({kinds})   a fact reported in {got['plain', 'fact']} of {got['plain']} entries the sources agree with")
    full = [who for who in said.values() if len(who) == len(readers)]
    if full and len(readers) > 1:
        by = Counter(sum(who.values()) for who in full)
        print(f"of the {len(full)} entries all have read: named by none {by[0]}, " + ", ".join(f"by {n} {by[n]}" for n in range(1, len(readers) + 1)))
        for label in readers:
            alone = sum(1 for who in full if not who[label] and any(v for k, v in who.items() if FAMILY[k] != FAMILY[label]))
            print(f"  {label:13} passed {alone} that a reader of another family named")


def same_fact(lang, fact, ours, theirs, variety=""):
    """Whether two writers say the same of one fact: a transcription by its stress or by its sounds, as the witness
    reads them, so two notations of one way of saying the word are not a disagreement."""
    if fact == "stressed syllable":
        a, b = witness.stress_place(ours), witness.stress_place(theirs)
        return bool(a and b and witness.same_stress(a, b))
    if fact == "sounds":
        return not witness.differences(lang, witness.sounds(lang, ours, variety), set(witness.sounds(lang, theirs, variety)), variety)
    return ours == theirs


def apart(lang, first, second, table):
    """One word as two writers wrote it: every fact of the first's entry a source states and the second's entry
    states too, as (fact, the source's verdict on the first, whether the two writers say the same)."""
    theirs, rows = witness.findings(lang, second, table), []
    for f in witness.findings(lang, first, table):
        lexeme = first["lexemes"][f["lexeme"]]
        other = next((g for g in theirs if g["fact"] == f["fact"] and g.get("variety") == f.get("variety")
                      and all(second["lexemes"][g["lexeme"]].get(k) == lexeme.get(k) for k in ("lemma", "pos"))), None)
        if other:
            rows.append((f["fact"], f["verdict"], same_fact(lang, f["fact"], f["was"], other["was"], f.get("variety") or "")))
    return rows


def pairs(lang, first, second):
    """Does a second writer saying otherwise point at a fault? Over the words two writers (folders under out/) have
    both written: how often a source contradicts the first where the two agree, and where they are apart."""
    def written(folder):
        return {f.stem: e for d in ingest_v4.dictionary_folders(lang, ingest_v4.OUT) if d.parent.name == folder for f in sorted(d.glob("*.json"))
                if not f.name.endswith(".meta.json") and isinstance(e := json.loads(f.read_text(encoding="utf-8")), dict) and e.get("lexemes")}
    one, two, table, n = written(first), written(second), witness.facts(lang) or {}, Counter()
    for word in sorted(set(one) & set(two)):
        n.update((fact, verdict == "differs", same) for fact, verdict, same in apart(lang, one[word], two[word], table))
    print(f"\nTWO WRITERS, {lang}: {first} beside {second}, {len(set(one) & set(two))} words. A source contradicts the first writer:")
    for fact in ("gender", "plural", "stressed syllable", "sounds"):
        alike, other = n[fact, True, True] + n[fact, False, True], n[fact, True, False] + n[fact, False, False]
        if alike and other:
            print(f"  {fact:18} where the two agree {n[fact, True, True]:3} of {alike:4} ({100 * n[fact, True, True] / alike:.0f}%)   where they are apart "
                  f"{n[fact, True, False]:3} of {other:3} ({100 * n[fact, True, False] / other:.0f}%)   "
                  f"so the second writer points at {n[fact, True, False]} of the {n[fact, True, True] + n[fact, True, False]} contradicted")


class Run:
    """Calls to several candidates at once, each plan held to its own number side by side; a candidate that meets
    its plan's wall is asked nothing more."""

    def __init__(self, asker=None):
        self.ask, self.walls, self.lock, self.got = asker or review_v4.ask, {}, threading.Lock(), Counter()
        self.gates = {cli: threading.Semaphore(n) for cli, n in AT_ONCE.items()}

    def each(self, tasks, do):
        def one(task):
            label = task[0]
            if label in self.walls:
                return
            with self.gates[SEATS[label].split(":")[0]]:
                if label in self.walls:
                    return
                try:
                    kind = do(*task)
                except review_v4.Wall as wall:
                    self.walls[label] = str(wall)[:120]
                    kind = "wall"
                except (RuntimeError, json.JSONDecodeError) as broken:  # not an answer: the next run asks again
                    print(f"{label} {task[1]}: {str(broken)[:200]}", flush=True)
                    kind = "error"
            with self.lock:
                self.got[label, kind] += 1
        with ThreadPoolExecutor(sum(AT_ONCE.values())) as workers:
            list(workers.map(one, tasks))
        for label in sorted({label for label, _ in self.got}):
            print(f"{label}: " + ", ".join(f"{kind} {n}" for (who, kind), n in sorted(self.got.items()) if who == label)
                  + (f"; stopped at a wall ({self.walls[label]})" if label in self.walls else ""))


def read(name, labels, langs, dry=False, asker=None):
    """Every named candidate reads every file of the set. An answer is kept as it came, with what it used beside it."""
    home, run = measure.MEASURE / name, Run(asker)
    tasks = [(label, f) for label in labels for lang in langs for f in sorted((home / "review").glob(f"{lang}-*.md"))
             if not (home / f"answers-{label}" / f.name).exists()]
    if dry:
        return print(f"{name}: {len(tasks)} files to read: " + ", ".join(f"{label} {sum(t[0] == label for t in tasks)}" for label in labels))

    def one(label, f):
        if (home / f"answers-{label}" / f.name).exists():  # another run, of other languages first, got here before
            return "have"
        answer, usage = run.ask(SEATS[label], f.read_text(encoding="utf-8"))
        found = measure.answers_of(answer)
        if not found:
            raise RuntimeError(f"no findings could be read in the answer: {answer[:120]!r}")
        folder = home / f"answers-{label}"
        folder.mkdir(parents=True, exist_ok=True)
        (folder / f.name).write_text(answer, encoding="utf-8")
        (folder / f"{f.stem}.usage.json").write_text(json.dumps({"seat": SEATS[label], **usage}, ensure_ascii=False) + "\n", encoding="utf-8")
        print(f"{label} {f.name}: {len(found)} entries answered, {sum(bool(v) for v in found.values())} with a finding", flush=True)
        return "read"
    run.each(tasks, one)


def ruling_text(item):
    lang = item["lang"]
    return review_v4.RULE.format(name=LANG_NAME[lang], headword=item["headword"], shown=measure.show(item["entry"]),
                                 faults=review_v4.part_of_review("## The faults\n\n", "\nDo not report").replace("{name}", LANG_NAME[lang]),
                                 definitions=review_v4.part_of_review("not faults:\n\n", "{ours}").replace("{name}", LANG_NAME[lang]) + "\n" + measure.OURS.get(lang, ""),
                                 findings=review_v4.listed([item["finding"]], {1: f"The writer: {item['rebuttal']}"}))


def rulings_of(langs):
    return [row for lang in langs for row in json.loads((measure.MEASURE / NAME / f"rulings-{lang}.json").read_text(encoding="utf-8"))]


def rule(labels, langs, dry=False, asker=None):
    """Every named candidate rules on every case, one case a call, as the review loop asks its third seat."""
    run = Run(asker)
    loops = {label: review_v4.Loop(RULED, {"judge": SEATS[label]}, dry=dry, asker=run.ask) for label in labels}

    def one(label, item):
        try:
            loops[label].unit(item, "rule", SEATS[label], ruling_text(item), None, review_v4.RULINGS)
        except review_v4.Stopped:
            return "to ask"
        return "ruled"
    run.each([(label, item) for label in labels for item in rulings_of(langs)], one)


def answers(name, label, lang):
    read, used = {}, Counter()
    for f in sorted((measure.MEASURE / name / f"answers-{label}").glob(f"{lang}-*.md")):
        read.update(measure.answers_of(f.read_text(encoding="utf-8")))
        usage = json.loads(f.with_name(f.stem + ".usage.json").read_text(encoding="utf-8")) if f.with_name(f.stem + ".usage.json").exists() else {}
        used.update({k: v for k, v in usage.items() if isinstance(v, (int, float)) and k in ("input", "output", "reasoning", "cost_usd")})
        used["files"] += 1
    return read, used


def excluded(lang):
    """The planted entries and ruling cases that are not counted: {headword: why}. Each fault was looked up in the
    language's dictionaries after the set was drawn (measure/judges/excluded.json), and one a dictionary does not
    bear out measures nothing. The entry stays in the files the readers were shown, so no answer is bought again."""
    path = measure.MEASURE / NAME / "excluded.json"
    return (json.loads(path.read_text(encoding="utf-8")) if path.exists() else {}).get(lang) or {}


def labels_on_file(name):
    return [label for label in SEATS if (measure.MEASURE / name / f"answers-{label}").is_dir()]


def spent(used):
    return f"{used['files']} files, {(used['input'] + used['output'] + used['reasoning']) / 1000:,.0f}k tokens" + (f", ${used['cost_usd']:.2f}" if used["cost_usd"] else "")


def tally_readers(langs):
    kinds = HARD_KINDS + measure.PLANTS
    print("THE READERS' SET: planted faults named, of those in the entries each has answered\n")
    print(f"{'':13}" + "".join(f"{k[:6]:>7}" for k in kinds) + f"{'hard':>9}{'easy':>7}  | a finding the bar counts, in entries: checked by hand, as written")
    heard = defaultdict(dict)  # (lang, id) -> label -> the counted faults it named, for the entries no fault was planted in
    for label in labels_on_file(NAME):
        got, alarms, used, missed = Counter(), Counter(), Counter(), []
        for lang in langs:
            read, use = answers(NAME, label, lang)
            used.update(use)
            if not read:
                continue
            items = json.loads((measure.MEASURE / NAME / f"sample-{lang}.json").read_text(encoding="utf-8"))
            put = json.loads((measure.MEASURE / NAME / f"planted-{lang}.json").read_text(encoding="utf-8"))
            for item in items:
                if item["id"] not in read or item["headword"] in excluded(lang):
                    continue
                findings = read[item["id"]]
                if item["part"] == "planted":
                    spec = put[item["headword"]]
                    found = named(spec, findings)
                    got[spec["kind"], found] += 1
                    got[spec["tier"], found] += 1
                    if not found:
                        missed.append(f"{lang} {item['headword']} ({spec['kind']})")
                else:
                    counted = {f["fault"] for f in findings} & set(COUNTED)
                    alarms[item["part"]] += 1
                    alarms[item["part"], "counted"] += bool(counted)
                    alarms[item["part"], "any"] += bool(findings)
                    heard[lang, item["id"]][label] = counted
        cell = lambda k: f"{got[k, True]}/{got[k, True] + got[k, False]}" if got[k, True] + got[k, False] else "-"  # noqa: E731
        print(f"{label:13}" + "".join(f"{cell(k):>7}" for k in kinds) + f"{cell('hard'):>9}{cell('easy'):>7}  | "
              f"{alarms['gold', 'counted']}/{alarms['gold']} (any finding {alarms['gold', 'any']}), {alarms['plain', 'counted']}/{alarms['plain']} (any {alarms['plain', 'any']})"
              f"  | {spent(used)}")
        if missed:
            print(f"{'':13}missed: " + ", ".join(missed))
    families = Counter()
    for said in heard.values():
        who = {FAMILY[label] for label, counted in said.items() if counted}
        families[len(who)] += 1
    if heard:
        print(f"\nthe {len(heard)} entries with no planted fault: a counted fault named by no family in {families[0]}, by one in {families[1]}, by two in {families[2]}, by all three in {families[3]}")


def council(votes, need):
    """How many of the entries a council would fault: votes is one tuple of yes and no an entry, a vote a member."""
    return sum(sum(v) >= need for v in votes)


def tally_council(langs, size=3):
    """What several readers together would have said, from the answers each gave alone: a planted fault named by
    any member, or by most; an entry with nothing planted faulted by any, or by most. Nothing is asked. "Most" on a
    clean entry is most faulting the entry, not most naming the same fault, so it is the council's worst case."""
    from itertools import combinations
    readers = [label for label in labels_on_file(NAME) if ":search" not in SEATS[label]]
    said, tokens = {label: {} for label in readers}, {}
    for label in readers:
        used = Counter()
        for lang in langs:
            read, use = answers(NAME, label, lang)
            used.update(use)
            put = json.loads((measure.MEASURE / NAME / f"planted-{lang}.json").read_text(encoding="utf-8"))
            for item in json.loads((measure.MEASURE / NAME / f"sample-{lang}.json").read_text(encoding="utf-8")) if read else []:
                if item["id"] in read and item["headword"] not in excluded(lang):
                    planted = item["part"] == "planted"
                    said[label][lang, item["id"]] = (planted, named(put[item["headword"]], read[item["id"]]) if planted
                                                     else bool({f["fault"] for f in read[item["id"]]} & set(COUNTED)))
        tokens[label] = used["input"] + used["output"] + used["reasoning"]
    print(f"\nCOUNCILS of {size}, from the answers each reader gave alone (planted faults named; clean entries faulted)\n")
    rows = []
    for members in [(r,) for r in readers] + list(combinations(readers, size)):
        both = set.intersection(*(set(said[m]) for m in members))
        faults = [tuple(said[m][k][1] for m in members) for k in sorted(both) if said[members[0]][k][0]]
        clean = [tuple(said[m][k][1] for m in members) for k in sorted(both) if not said[members[0]][k][0]]
        most = len(members) // 2 + 1
        rows.append((len(members), -council(faults, most), council(clean, most), "+".join(members), faults, clean, most, sum(tokens[m] for m in members)))
    for n, _, _, name, faults, clean, most, used in sorted(rows):
        text = f"{name:22} alone: {council(faults, 1)}/{len(faults)}, {council(clean, 1)}/{len(clean)}" if n == 1 else \
            (f"{name:22} any: {council(faults, 1)}/{len(faults)}, {council(clean, 1)}/{len(clean)}   most: {council(faults, most)}/{len(faults)}, {council(clean, most)}/{len(clean)}"
             f"   all: {council(faults, n)}/{len(faults)}, {council(clean, n)}/{len(clean)}")
        print(f"  {text}   {used / 1000:,.0f}k tokens")


def tally_rulings(langs):
    rows = [row for row in rulings_of(langs) if row["headword"] not in excluded(row["lang"])]
    by_key = {(r["lang"], r["headword"], r["entry_sha"]): r for r in rows}
    seats = {seat: label for label, seat in SEATS.items()}
    got, used, wrong = defaultdict(Counter), defaultdict(Counter), defaultdict(list)
    for path in sorted((review_v4.OUT / RULED).glob("*/*.rule.*.json")) if (review_v4.OUT / RULED).is_dir() else []:
        record = json.loads(path.read_text(encoding="utf-8"))
        item, label = by_key.get((record["language"], record["headword"], record["entry_sha"])), seats.get(record["seat"])
        if not item or not label or record["asked"] != ruling_text(item):
            continue
        ruling = review_v4.by_number(record["answer"], "rulings").get(1) or {}
        right = bool(ruling.get("upheld")) == item["true"]
        kind = "judgement" if item["kind"] in ("sense", "pos", "rare") else "fact"
        got[label][kind, item["true"], right] += 1
        got[label][item["kind"], right] += 1
        usage = record.get("usage") or {}
        used[label].update({k: v for k, v in usage.items() if isinstance(v, (int, float)) and k in ("input", "output", "reasoning", "cost_usd")})
        used[label]["files"] += 1
        if not right:
            wrong[label].append(f"{item['lang']} {item['headword']} ({item['kind']}): {'dismissed a true finding' if item['true'] else 'upheld a false one'}")
    print(f"\nTHE RULINGS: {len(rows)} cases. A fact is true or false by a source or by the entry itself; a judgement is a sense said to be missing.\n")
    print(f"{'':13}{'true facts upheld':>19}{'false facts dismissed':>23}{'core sense: upheld':>20}{'rare sense: dismissed':>23}")
    for label in SEATS:
        c = got.get(label)
        if not c:
            continue
        cell = lambda kind, true: f"{c[kind, true, True]}/{c[kind, true, True] + c[kind, true, False]}"  # noqa: E731
        print(f"{label:13}{cell('fact', True):>19}{cell('fact', False):>23}{cell('judgement', True):>20}{cell('judgement', False):>23}  | {spent(used[label])}")
        if wrong[label]:
            print(f"{'':13}wrong: " + "; ".join(wrong[label]))


def tally_cross(langs):
    readers, writers = labels_on_file(CROSS), list(WRITERS)
    if not readers:
        return
    counted, every, n, named_by = defaultdict(Counter), defaultdict(Counter), defaultdict(Counter), defaultdict(dict)
    for label in readers:
        for lang in langs:
            read, _ = answers(CROSS, label, lang)
            for item in json.loads((measure.MEASURE / CROSS / f"sample-{lang}.json").read_text(encoding="utf-8")) if read else []:
                if item["id"] in read:
                    findings = read[item["id"]]
                    n[label][item["writer"]] += 1
                    counted[label][item["writer"]] += any(f["fault"] in COUNTED for f in findings)
                    every[label][item["writer"]] += len(findings)
                    named_by[lang, item["headword"], item["writer"]][label] = any(f["fault"] in COUNTED for f in findings)
    print("\nONE ANOTHER: entries in a hundred in which the reader (a row) names a fact, a claim or a core sense missing, by who wrote them (a column)\n")
    print(f"{'':13}" + "".join(f"{w:>8}" for w in writers) + f"{'all':>8}   own family, the others   findings an entry")
    for label in readers:
        rate = lambda ws: 100 * sum(counted[label][w] for w in ws) / max(1, sum(n[label][w] for w in ws))  # noqa: E731
        own = [w for w in writers if FAMILY[w] == FAMILY[label]]
        print(f"{label:13}" + "".join(f"{rate([w]):>8.0f}" for w in writers) + f"{rate(writers):>8.0f}   {rate(own):>10.0f}, {rate([w for w in writers if w not in own]):>10.0f}"
              f"   {sum(every[label].values()) / max(1, sum(n[label].values())):>8.1f}")
    print("\nby writer: entries a reader of each family faults alike (a counted fault named by readers of two families or more, of the entries all have read)")
    for writer in writers:
        full = [said for (_, _, w), said in named_by.items() if w == writer and len(said) == len(readers)]
        two = sum(len({FAMILY[label] for label, yes in said.items() if yes}) >= 2 for said in full)
        print(f"  {writer:8} {two} of {len(full)}" + (f" ({100 * two / len(full):.0f}%)" if full else ""))


if __name__ == "__main__":
    ap = argparse.ArgumentParser()
    ap.add_argument("--langs", default=",".join(TARGET_LANGUAGES))
    ap.add_argument("--seed", default="2026-12-03")
    ap.add_argument("--build", action="store_true")
    ap.add_argument("--cross-build", action="store_true")
    ap.add_argument("--read", default="", help="the candidates that read, by name: " + ", ".join(SEATS))
    ap.add_argument("--real-build", action="store_true", help="the set of the writer's real mistakes, from the sources")
    ap.add_argument("--name", default=NAME, choices=(NAME, CROSS, REAL), help="with --read: which set")
    ap.add_argument("--rule", default="", help="the candidates that rule")
    ap.add_argument("--dry", action="store_true", help="say what would be asked and ask nothing")
    ap.add_argument("--tally", action="store_true")
    ap.add_argument("--council", type=int, default=0, help="what councils of this many readers would have said, from the answers on file")
    ap.add_argument("--pairs", default="", help="two writers' folders under out/, with a comma: where they are apart, is a source against the first?")
    a = ap.parse_args()
    langs = a.langs.split(",")
    if a.build:
        build(langs, a.seed)
    if a.cross_build:
        cross_build(langs, a.seed)
    if a.real_build:
        real_build(langs, a.seed)
    if a.read:
        read(a.name, a.read.split(","), langs, a.dry)
    if a.rule:
        rule(a.rule.split(","), langs, a.dry)
    if a.pairs:
        for lang in langs:
            pairs(lang, *a.pairs.split(","))
    if a.council:
        tally_council(langs, a.council)
    if a.tally:
        tally_readers(langs)
        tally_rulings(langs)
        tally_cross(langs)
        tally_real(langs)
