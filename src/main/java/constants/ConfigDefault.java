package constants;

public final class ConfigDefault {

    public static final String BASE_URL = "https://userinyerface.com/";
    public static final String BROWSER = "chromium".trim().toLowerCase();
    public static final String HEADLESS = "true";
    public static final String TIMEOUT_MS = "15000";
    public static final String SLOW_MO_MS = "0";
    public static final String VIEWPORT_WIDTH = "1366";
    public static final String VIEWPORT_HEIGHT = "768";
    public static final String AVATAR_IMAGE = "src/test/resources/image/avatar_photo.png";
    public static final String REQUIRED_INTEREST_COUNT = "3";

    private ConfigDefault() {
    }
}
