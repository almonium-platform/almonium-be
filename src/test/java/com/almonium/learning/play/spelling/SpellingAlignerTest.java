package com.almonium.learning.play.spelling;

import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.learning.play.spelling.SpellingAligner.Cell;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SpellingAlignerTest {

    private static String cells(String word, String ipa) {
        return SpellingAligner.align(word, ipa)
                .map(cells -> String.join(
                        " ",
                        cells.stream()
                                .map(cell -> cell.letters() + "=" + cell.sound())
                                .toList()))
                .orElse("none");
    }

    @ParameterizedTest(name = "{0} over {1}")
    @CsvSource(
            delimiter = '|',
            value = {
                "conscience|/ˈkɒn.ʃəns/|c=ˈk o=ɒ n=n sci=ʃ e=ə n=n ce=s",
                "wretch|/ˈɹetʃ/|wr=ˈɹ e=e tch=tʃ",
                "knowledge|/ˈnɒ.lɪdʒ/|kn=ˈn ow=ɒ l=l e=ɪ dge=dʒ",
                "anguish|/ˈæŋ.ɡwɪʃ/|a=ˈæ n=ŋ gu=ɡw i=ɪ sh=ʃ",
                "night|/ˈnaɪt/|n=ˈn igh=aɪ t=t",
                "phone|/ˈfəʊn/|ph=ˈf o=əʊ n=n e=",
                "nation|/ˈneɪ.ʃən/|n=ˈn a=eɪ ti=ʃ o=ə n=n",
                "chaperone|/ˈʃæp.ə.ɹəʊn/|ch=ˈʃ a=æ p=p e=ə r=ɹ o=əʊ n=n e=",
                "science|/ˈsaɪ.əns/|sc=ˈs i=aɪ e=ə n=n ce=s",
                "algorithm|/ˈæl.ɡə.ɹɪ.ðəm/|a=ˈæ l=l g=ɡ o=ə r=ɹ i=ɪ th=ð m=əm"
            })
    @DisplayName("Lays each letter group over the sound it stands for, stress kept on the sound")
    void aligns(String word, String ipa, String expected) {
        assertThat(cells(word, ipa)).isEqualTo(expected);
    }

    @Test
    @DisplayName("A word the table cannot cover has no alignment")
    void refusesLoans() {
        assertThat(SpellingAligner.align("cello", "/ˈtʃe.ləʊ/")).isEmpty();
    }

    @Test
    @DisplayName("Joins diphthongs and affricates and carries the stress mark onto the next sound")
    void readsSounds() {
        assertThat(SpellingAligner.sounds("/ˌkɒn.ʃiˈen.tʃəs/"))
                .containsExactly("ˌk", "ɒ", "n", "ʃ", "i", "ˈe", "n", "tʃ", "ə", "s");
    }

    @Test
    @DisplayName("Marks a rare spelling of a sound and a silent group, never schwa or the silent final e")
    void marksUnusualGroups() {
        Map<String, Integer> sounds = Map.of("ʃ", 100, "ə", 100, "", 100);
        Map<String, Integer> pairs = Map.of("sh|ʃ", 60, "sci|ʃ", 2, "e|ə", 3, "e|", 50, "k|", 5);
        assertThat(SoundSpellingIndex.unusual(new Cell("sci", "ʃ"), sounds, pairs))
                .isTrue();
        assertThat(SoundSpellingIndex.unusual(new Cell("sh", "ʃ"), sounds, pairs))
                .isFalse();
        assertThat(SoundSpellingIndex.unusual(new Cell("e", "ə"), sounds, pairs))
                .isFalse();
        assertThat(SoundSpellingIndex.unusual(new Cell("e", ""), sounds, pairs)).isFalse();
        assertThat(SoundSpellingIndex.unusual(new Cell("k", ""), sounds, pairs)).isTrue();
    }

    @Test
    @DisplayName("Homophones compare without slashes, dots, stress or notation differences")
    void soundKey() {
        assertThat(SoundSpellingIndex.soundKey("/ˈɹetʃ/")).isEqualTo(SoundSpellingIndex.soundKey("/ˈretʃ/"));
        assertThat(List.of(SoundSpellingIndex.soundKey("/ˈkʌl.ə/"))).containsExactly("kʌlə");
    }
}
