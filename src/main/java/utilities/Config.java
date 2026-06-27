package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Chargement de la configuration de l'application.
 *
 * <p>Les valeurs sont recherchees dans l'ordre suivant :</p>
 * <ol>
 *     <li>variables d'environnement (prioritaires) ;</li>
 *     <li>fichier {@code config.properties} a la racine du projet ;</li>
 *     <li>fichier {@code config.properties} present dans le classpath
 *         (dossier {@code src/main/resources}).</li>
 * </ol>
 *
 * <p>Aucune valeur sensible n'est codee en dur : la cle d'API doit etre
 * fournie via l'une de ces sources (voir {@code config.properties.example}).</p>
 */
public final class Config {

    private static final Properties PROPS = new Properties();

    static {
        Path local = Paths.get("config.properties");
        if (Files.exists(local)) {
            try (InputStream in = Files.newInputStream(local)) {
                PROPS.load(in);
            } catch (IOException ignored) {
                // Fichier illisible : on se rabat sur les autres sources.
            }
        } else {
            try (InputStream in = Config.class.getClassLoader()
                    .getResourceAsStream("config.properties")) {
                if (in != null) {
                    PROPS.load(in);
                }
            } catch (IOException ignored) {
                // Ressource absente : on se rabat sur les variables d'environnement.
            }
        }
    }

    private Config() {
    }

    /**
     * Renvoie la valeur associee a une cle, ou {@code defaultValue} si absente.
     * Une variable d'environnement de meme nom est prioritaire sur le fichier.
     */
    public static String get(String key, String defaultValue) {
        String env = System.getenv(key);
        if (env != null && !env.trim().isEmpty()) {
            return env;
        }
        return PROPS.getProperty(key, defaultValue);
    }
}
