package utilities;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Construction de l'URL d'appel a l'API OpenWeatherMap.
 *
 * <p>La cle d'API et la ville sont lues depuis la configuration
 * ({@link Config}) et ne sont jamais codees en dur dans le code source.</p>
 */
public class API {

    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/weather";

    private API() {
    }

    /**
     * Construit l'URL complete de la requete meteo.
     *
     * @return l'URL prete a etre appelee
     * @throws IllegalStateException si la cle d'API n'est pas configuree
     */
    public static String getURL() {
        String apiKey = Config.get("OPENWEATHER_API_KEY", "");
        String city = Config.get("OPENWEATHER_CITY", "Paris");

        if (apiKey.trim().isEmpty()) {
            throw new IllegalStateException(
                    "Cle API manquante. Definissez la variable d'environnement "
                    + "OPENWEATHER_API_KEY, ou renseignez-la dans le fichier "
                    + "config.properties (voir config.properties.example).");
        }

        return BASE_URL + "?q=" + encode(city) + "&appid=" + apiKey;
    }

    private static String encode(String value) {
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            return value;
        }
    }
}
