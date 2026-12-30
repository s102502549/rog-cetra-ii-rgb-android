package tw.cetralight;

import android.content.Context;
import android.os.Build;

import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/** Both renderers use the same local messages and the system's per-app locale. */
final class LocalText {
    private final JSONObject messages;

    LocalText(Context context) {
        android.content.res.Configuration config = context.getResources().getConfiguration();
        Locale locale = Build.VERSION.SDK_INT >= 24 ? config.getLocales().get(0) : config.locale;
        String tag = language(locale);
        String path = "locales/" + tag + ".json";
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                context.getAssets().open(path), StandardCharsets.UTF_8))) {
            StringBuilder data = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) data.append(line);
            messages = new JSONObject(data.toString());
            messages.put("language", tag);
            messages.put("version", BuildConfig.VERSION_NAME);
        } catch (IOException | JSONException e) {
            throw new IllegalStateException(path, e);
        }
    }

    static String language(Locale locale) {
        String lang = locale.getLanguage();
        if ("zh".equals(lang)) {
            String script = locale.getScript();
            if ("Hans".equals(script)) return "zh-Hans";
            if ("Hant".equals(script)) return "zh-Hant";
            String region = locale.getCountry();
            return "CN".equals(region) || "SG".equals(region) ? "zh-Hans" : "zh-Hant";
        }
        switch (lang) {
            case "in": return "id";
            case "id": case "ja": case "ko": case "fr": case "es": case "de": case "pt":
                return lang;
            default: return "en";
        }
    }

    String get(String key) { return messages.optString(key, key); }
    String json() { return messages.toString(); }
}
