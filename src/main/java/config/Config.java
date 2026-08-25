package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import constants.ConfigDefault;
import constants.ConfigKey;

public final class Config {

    private static final String CONFIG_RESOURCE = "config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private Config() {
    }

    public static String baseUrl() {
        return get(ConfigKey.BASE_URL, ConfigDefault.BASE_URL);
    }

    public static String browser() {
        return get(ConfigKey.BROWSER, ConfigDefault.BROWSER).trim().toLowerCase();
    }

    public static boolean headless() {
        return get(ConfigKey.HEADLESS, ConfigDefault.HEADLESS, Boolean.class);
    }

    public static int timeoutMs() {
        return get(ConfigKey.TIMEOUT_MS, ConfigDefault.TIMEOUT_MS, Integer.class);
    }

    public static double slowMoMs() {
        return get(ConfigKey.SLOW_MO_MS, ConfigDefault.SLOW_MO_MS, Double.class);
    }

    public static int viewportWidth() {
        return get(ConfigKey.VIEWPORT_WIDTH, ConfigDefault.VIEWPORT_WIDTH, Integer.class);
    }

    public static int viewportHeight() {
        return get(ConfigKey.VIEWPORT_HEIGHT, ConfigDefault.VIEWPORT_HEIGHT, Integer.class);
    }

    public static String avatarImagePath() {
        return get(ConfigKey.AVATAR_IMAGE, ConfigDefault.AVATAR_IMAGE);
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

    private static <T> T get(String key, String defaultValue, Class<T> dataType) {
        String value = get(key, defaultValue);
        try {
            if (dataType.equals(Integer.class)) {
                return dataType.cast(Integer.parseInt(value));
            } else if (dataType.equals(Double.class)) {
                return dataType.cast(Double.parseDouble(value));
            } else if (dataType.equals(Boolean.class)) {
                return dataType.cast(Boolean.parseBoolean(value));
            } else {
                throw new IllegalArgumentException("Unsupported type: " + dataType);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid numeric value for config data '%s' : '%s'".formatted(key, value));
        }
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
