package config;

import java.util.Objects;

import org.slf4j.LoggerFactory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public final class DriverFactory {

    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static Page createPage() {
        Playwright playwright = Playwright.create();
        Browser browser = launchBrowser(playwright);
        Browser.NewContextOptions contextOptions =
            new Browser.NewContextOptions().setViewportSize(Config.viewportWidth(), Config.viewportHeight());
        BrowserContext context = browser.newContext(contextOptions);
        context.setDefaultTimeout(Config.timeoutMs());
        Page page = context.newPage();
        page.setDefaultTimeout(Config.timeoutMs());

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(page);
        return page;
    }

    public static Page getPage() {
        Page page = PAGE.get();
        if (page == null) {
            throw new IllegalStateException("Playwright page was not initialized");
        }
        return page;
    }

    public static void close() {
        close(PAGE.get());
        close(CONTEXT.get());
        close(BROWSER.get());
        close(PLAYWRIGHT.get());

        PAGE.remove();
        CONTEXT.remove();
        BROWSER.remove();
        PLAYWRIGHT.remove();
    }

    private static Browser launchBrowser(Playwright playwright) {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
            .setHeadless(Config.headless())
            .setSlowMo(Config.slowMoMs());

        String browserName = Config.browser();
        Objects.requireNonNull(browserName, "Browser name cannot be null");

        return switch (browserName) {
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            case "chromium" -> playwright.chromium().launch(options);
            default -> throw new IllegalArgumentException("Unsupported browser: " + Config.browser());
        };
    }

    private static void close(AutoCloseable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception exception) {
            LoggerFactory.getLogger(DriverFactory.class).warn(exception.getMessage(), exception);
        }
    }
}
