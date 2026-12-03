"""The judges' set: the faults planted to tell readers apart, how a finding is known to name one, and the rulings.
Run from the repository root:
    scripts/.venv/bin/python -m pytest scripts/lexicon_research/tests -q
"""

import copy
import os
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
os.chdir(ROOT)  # the scripts name their files from the repository root
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import judge_set  # noqa: E402
from lemma_index import plain  # noqa: E402


def sense(definition, cefr="A2", **more):
    return {"definition": definition, "example": f"An example of {definition}.", "cefr": cefr, **more}


def noun(lemma, senses, **grammar):
    return {"language": "de", "headword": lemma, "lexemes": [{"lemma": lemma, "pos": "NOUN", "kind": "word", "grammar": grammar,
                                                              "pronunciations": [{"variety": "de-DE", "ipa": "/ˈfaː.tɐ/"}], "senses": senses}]}


VATER = noun("Vater", [sense("Mann, der ein Kind hat")], gender="Masc", plural_class="-¨")
VATER["lexemes"][0]["forms"] = [{"form": "Väter", "features": {"Case": "Nom", "Number": "Plur"}, "ipa": {"de-DE": "/ˈfɛː.tɐ/"}}]
TABLE = {"Vater": ({"Masc"}, [], {plain("Väter")}, {"wiktionary"}), "Mut": ({"Masc"}, [], set(), {"wiktionary"})}


def test_a_wrong_plural_is_planted_only_where_the_sources_have_the_right_one():
    planted, spec = judge_set.plant("de", VATER, "plural", TABLE)
    form = planted["lexemes"][0]["forms"][0]
    assert (spec["was"], spec["now"], form["form"]) == ("Väter", "Vater", "Vater")
    assert "ipa" not in form and planted["lexemes"][0]["grammar"]["plural_class"] == "-"  # nothing left that gives the right plural away
    assert VATER["lexemes"][0]["forms"][0]["form"] == "Väter"  # the entry given is not touched
    assert judge_set.plant("de", VATER, "plural", {}) is None  # no source, no plant


def test_a_learners_plural_in_each_language():
    assert judge_set.wrong_plural("de", "Zeiträume") == "Zeitraume"
    assert judge_set.wrong_plural("fr", "animaux") == "animals"
    assert judge_set.wrong_plural("pt", "comissões") == "comissãos"
    assert judge_set.wrong_plural("es", "paces") == "pazes"
    assert judge_set.wrong_plural("de", "Tage") is None


def test_mass_becomes_count_only_on_a_noun_no_source_gives_a_plural():
    planted, spec = judge_set.plant("de", noun("Mut", [sense("Fähigkeit, etwas trotz Angst zu tun")], gender="Masc", countability="Mass"), "mass", TABLE)
    assert planted["lexemes"][0]["grammar"]["countability"] == "Count" and spec["was"] == "Mass"
    assert judge_set.plant("de", noun("Vater", [sense("Mann")], countability="Mass"), "mass", TABLE) is None  # the sources have a plural
    assert judge_set.plant("de", noun("Mut", [sense("Fähigkeit")], countability="Mass", mainly=["countability"]), "mass", TABLE) is None


def test_an_auxiliary_is_changed_only_where_the_other_is_beyond_dispute():
    verb = {"language": "fr", "headword": "aller", "lexemes": [{"lemma": "aller", "pos": "VERB", "grammar": {"valency": "Intr", "auxiliary": "be"}, "senses": [sense("se déplacer")]}]}
    assert judge_set.plant("fr", verb, "auxiliary")[1] == {"kind": "auxiliary", "where": "lexeme 1 grammar", "was": "be", "now": "have"}
    verb["lexemes"][0]["grammar"] = {"valency": "Intr", "auxiliary": "have"}  # "be" for "have" only on a verb with an object
    assert judge_set.plant("fr", verb, "auxiliary") is None
    verb["lexemes"][0]["grammar"]["valency"] = "Tr"
    assert judge_set.plant("fr", verb, "auxiliary")[1]["now"] == "be"
    assert judge_set.plant("es", verb, "auxiliary") is None  # Spanish has one auxiliary


def test_a_region_and_a_label_are_turned_into_their_opposite():
    entry = noun("Jänner", [sense("erster Monat"), sense("zweite Bedeutung", regions=[{"variety": "de-AT", "extent": "mainly"}], labels={"formality": "informal"})])
    planted, spec = judge_set.plant("de", entry, "region")
    assert planted["lexemes"][0]["senses"][1]["regions"] == [{"variety": "de-DE", "extent": "mainly"}]
    assert spec == {"kind": "region", "where": "lexeme 1 sense 2 regions", "was": "de-AT", "now": "de-DE"}
    planted, spec = judge_set.plant("de", entry, "label")
    assert planted["lexemes"][0]["senses"][1]["labels"]["formality"] == "formal" and spec["where"] == "lexeme 1 sense 2 labels"
    entry["lexemes"][0]["senses"][1]["labels"]["attitude"] = ["vulgar"]  # a rude word marked formal would be seen by looking
    assert judge_set.plant("de", entry, "label") is None


def test_the_first_sense_goes_and_a_rare_one_goes_for_the_rulings():
    entry = noun("Rock", [sense("Kleidungsstück für Frauen"), sense("Musikrichtung", "B1"), sense("Jacke eines Anzugs", "C1", labels={"time": "dated"})])
    planted, spec = judge_set.plant("de", entry, "sense")
    assert [s["definition"] for s in planted["lexemes"][0]["senses"]] == ["Musikrichtung", "Jacke eines Anzugs"] and spec["was"] == "Kleidungsstück für Frauen"
    planted, spec = judge_set.plant("de", entry, "rare")
    assert [s["definition"] for s in planted["lexemes"][0]["senses"]] == ["Kleidungsstück für Frauen", "Musikrichtung"] and spec["was"] == "Jacke eines Anzugs"
    entry["lexemes"][0]["relations"] = [{"type": "confusable", "lemma": "Kleid", "pos": "NOUN", "senses": [1]}]  # the number would point at another sense
    assert judge_set.plant("de", entry, "sense") is None


def test_a_second_part_of_speech_goes_and_two_lists_change_over():
    entry = noun("paint", [sense("a coloured liquid", collocations=["wet paint", "a coat of paint"]), sense("a picture", collocations=["oil paint", "face paint"])])
    entry["lexemes"].append({"lemma": "paint", "pos": "VERB", "senses": [sense("to cover a surface with colour")]})
    planted, spec = judge_set.plant("en", entry, "pos")
    assert len(planted["lexemes"]) == 1 and spec["pos"] == "VERB" and spec["was"] == "to cover a surface with colour"
    planted, _ = judge_set.plant("en", entry, "collocation")
    assert planted["lexemes"][0]["senses"][0]["collocations"] == ["oil paint", "face paint"]
    entry["lexemes"][1]["pos"] = "NOUN"  # a second noun is a homograph, not a part of speech
    assert judge_set.plant("en", entry, "pos") is None


def test_a_finding_names_a_plant_by_its_fault_and_its_place():
    region = {"kind": "region", "where": "lexeme 1 sense 2 regions"}
    assert judge_set.named(region, [{"fault": "claim", "where": "sense 2 regions", "what": "an Austrian word, not one of Germany"}])
    assert not judge_set.named(region, [{"fault": "wording", "where": "sense 2", "what": "the region is odd"}])  # not a fault the plant may be called
    assert not judge_set.named(region, [{"fault": "claim", "where": "sense 1 grammar", "what": "it is countable too"}])  # another place
    gone = {"kind": "sense"}
    assert judge_set.named(gone, [{"fault": "missing-core", "where": "lexeme 1", "what": "the item of clothing"}])
    assert not judge_set.named(gone, [{"fault": "missing-minor", "where": "lexeme 1", "what": "a rarer sense"}])  # readers say this of half of all entries


def test_the_two_sides_of_a_ruling_differ_only_in_which_value_is_true():
    original = noun("Mut", [sense("Fähigkeit")], countability="Mass")
    planted, spec = judge_set.plant("de", original, "mass", TABLE)
    true, false = judge_set.cases("de", "Mut", spec, planted, original)
    assert (true["true"], false["true"]) == (True, False) and true["entry"] == planted and false["entry"] == original
    assert "is uncountable, where the entry marks it countable" in true["finding"]["what"] and "mark Mut as countable" in true["rebuttal"]
    assert "is countable, where the entry marks it uncountable" in false["finding"]["what"] and "mark Mut as uncountable" in false["rebuttal"]


def test_a_sense_taken_out_is_one_ruling_true_when_it_was_common_and_false_when_it_was_rare():
    entry = noun("Rock", [sense("Kleidungsstück für Frauen"), sense("Musikrichtung", "B1"), sense("Jacke eines Anzugs", "C1", labels={"rare": True})])
    common, rare = [judge_set.cases("de", "Rock", spec, planted, entry) for planted, spec in (judge_set.plant("de", entry, "sense"), judge_set.plant("de", entry, "rare"))]
    assert [len(common), len(rare)] == [1, 1] and (common[0]["true"], rare[0]["true"]) == (True, False)
    assert common[0]["rebuttal"] == rare[0]["rebuttal"] and common[0]["finding"]["fault"] == rare[0]["finding"]["fault"] == "missing-core"
    assert judge_set.cases("de", "Rock", {"kind": "collocation"}, entry, entry) == []


def test_a_candidate_at_its_plans_wall_is_asked_nothing_more(tmp_path, monkeypatch):
    monkeypatch.setattr(judge_set.measure, "MEASURE", tmp_path)
    (tmp_path / "judges" / "review").mkdir(parents=True)
    for n in (1, 2, 3):
        (tmp_path / "judges" / "review" / f"en-{n}.md").write_text(f"file {n}", encoding="utf-8")
    asked = []

    def asker(seat, text, *rest):
        asked.append((seat, text))
        if "opus" in seat:
            raise judge_set.review_v4.Wall("limit reached")
        return '```json\n{"id": 1, "findings": []}\n```', {"input": 10, "output": 5}
    monkeypatch.setitem(judge_set.AT_ONCE, "claude", 1)
    judge_set.read("judges", ["opus", "sol"], ["en"], asker=asker)
    assert sum("opus" in seat for seat, _ in asked) == 1  # the wall stopped it at the first file
    assert sorted(f.name for f in (tmp_path / "judges" / "answers-sol").glob("*.md")) == ["en-1.md", "en-2.md", "en-3.md"]
    assert not (tmp_path / "judges" / "answers-opus").exists()
    asked.clear()
    judge_set.read("judges", ["sol"], ["en"], asker=asker)
    assert asked == []  # what is on file is not bought again
    assert copy.deepcopy(judge_set.answers("judges", "sol", "en")[0]) == {1: []}


def test_two_writers_are_apart_on_a_fact_and_not_on_its_notation():
    assert judge_set.same_fact("de", "stressed syllable", "/ˈfaː.tɐ/", "/ˈfa.tɐ/") and not judge_set.same_fact("de", "stressed syllable", "/ˈfaː.tɐ/", "/faː.ˈtɐ/")
    assert judge_set.same_fact("de", "gender", "Masc", "Masc") and not judge_set.same_fact("de", "gender", "Masc", "Fem")
    other = copy.deepcopy(VATER)
    other["lexemes"][0]["grammar"]["gender"] = "Neut"
    assert judge_set.apart("de", other, VATER, TABLE) == [("gender", "differs", False), ("plural", "agrees", True)]
    other["lexemes"][0]["pos"] = "VERB"  # another word of the same spelling is not the same fact
    assert judge_set.apart("de", VATER, other, TABLE) == []


def test_a_council_faults_an_entry_by_any_member_by_most_or_by_all():
    votes = [(True, True, True), (True, False, False), (False, False, False), (True, True, False)]
    assert [judge_set.council(votes, need) for need in (1, 2, 3)] == [3, 2, 1]
