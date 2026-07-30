package config;

import constants.ConfigKey;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {

    private static final String CONFIG_RESOURCE = "config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private Config() {
    }

    public static String baseUrl() {
        return get(ConfigKey.BASE_URL, "https://userinyerface.com/");
    }

    public static String browser() {
        return get(ConfigKey.BROWSER, "chromium").trim().toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get(ConfigKey.HEADLESS, "true"));
    }

    public static int timeoutMs() {
        return Integer.parseInt(get(ConfigKey.TIMEOUT_MS, "10000"));
    }

    public static double slowMoMs() {
        return Double.parseDouble(get(ConfigKey.SLOW_MO_MS, "0"));
    }

    public static int viewportWidth() {
        return Integer.parseInt(get(ConfigKey.VIEWPORT_WIDTH, "1366"));
    }

    public static int viewportHeight() {
        return Integer.parseInt(get(ConfigKey.VIEWPORT_HEIGHT, "768"));
    }

    public static String avatarImagePath() {
        return get(ConfigKey.AVATAR_IMAGE, "src/test/resources/image/avatar_photo.png");
    }

    public static int requiredInterestCount() {
        return Integer.parseInt(get(ConfigKey.REQUIRED_INTEREST_COUNT, "3"));
    }

    private static String get(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String environmentValue = System.getenv(key.toUpperCase().replace('.', '_'));
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        return PROPERTIES.getProperty(key, defaultValue);
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream stream = Config.class.getClassLoader().getResourceAsStream(CONFIG_RESOURCE)) {
            if (stream != null) {
                properties.load(stream);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load " + CONFIG_RESOURCE, e);
        }
        return properties;
    }
}
