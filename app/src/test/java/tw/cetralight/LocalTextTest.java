package tw.cetralight;

import java.util.Locale;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class LocalTextTest {
    @Test public void systemLanguageSelectsBundledMessages() {
        String[][] tags = {
                {"zh-TW","zh-Hant"}, {"zh-HK","zh-Hant"}, {"zh-Hans-TW","zh-Hans"},
                {"zh-Hant-CN","zh-Hant"}, {"zh-SG","zh-Hans"}, {"zh-CN","zh-Hans"},
                {"es-MX","es"}, {"pt-BR","pt"}, {"id-ID","id"}, {"in-ID","id"},
                {"ja-JP","ja"}, {"ko-KR","ko"}, {"fr-CA","fr"}, {"de-AT","de"},
                {"en-US","en"}, {"sv-SE","en"}
        };
        for (String[] pair : tags) {
            assertEquals(pair[0], pair[1], LocalText.language(Locale.forLanguageTag(pair[0])));
        }
    }
}
