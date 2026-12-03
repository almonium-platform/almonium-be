"""What the data repository takes in: every folder of the dictionary's entries, and nothing else."""
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import lexicon_data_sync  # noqa: E402
import v3_entries  # noqa: E402


def test_a_folder_written_for_the_dictionary_on_another_plan_is_shared(tmp_path, monkeypatch):
    monkeypatch.setattr(lexicon_data_sync, "OUT", tmp_path)
    monkeypatch.setattr(v3_entries, "writers", lambda: [])
    for name in ("cc-claude-opus-5-5-v4", "review-writer-agy-neon-medium-healthy", "review-hard-agy-neon-medium", "logs"):
        (tmp_path / name).mkdir()
    (tmp_path / "review-writer-agy-neon-medium-healthy" / lexicon_data_sync.SPOKEN_FOR).write_text("")

    assert lexicon_data_sync.entry_dirs() == ["cc-claude-opus-5-5-v4", "review-writer-agy-neon-medium-healthy"]


def test_what_a_machine_keeps_for_itself_is_not_shared(tmp_path, monkeypatch):
    monkeypatch.setattr(lexicon_data_sync, "OUT", tmp_path)
    for name in ("ingest-state", "repair-state", "repair", "cc-claude-opus-5-5-v4"):
        (tmp_path / name).mkdir()
    monkeypatch.setattr(v3_entries, "writers", lambda: ["ingest-state", "repair-state"])  # as it took them for older writers

    assert lexicon_data_sync.entry_dirs() == ["cc-claude-opus-5-5-v4", "repair"]


def test_a_new_record_without_a_machine_is_given_this_one(tmp_path, monkeypatch):
    import json
    import socket
    import subprocess

    monkeypatch.setattr(lexicon_data_sync, "OUT", tmp_path)
    monkeypatch.setattr(lexicon_data_sync, "DATA", tmp_path / ".git")
    monkeypatch.setattr(socket, "gethostname", lambda: "yoga")
    subprocess.run(["git", "init", "-q", str(tmp_path)], check=True)
    folder = tmp_path / "cc-claude-opus-5-5-v4" / "es"
    folder.mkdir(parents=True)
    (folder / "niñez.meta.json").write_text(json.dumps({"model": "claude-opus-5-5"}))
    (folder / "naval.meta.json").write_text(json.dumps({"model": "claude-opus-5-5", "written_on": "almonium"}))

    assert lexicon_data_sync.name_the_machine() == 1
    assert json.loads((folder / "niñez.meta.json").read_text())["written_on"] == "yoga"
    assert json.loads((folder / "naval.meta.json").read_text())["written_on"] == "almonium"
