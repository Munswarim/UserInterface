package components;

import com.microsoft.playwright.Page;

public class Stopwatch {

    private static final String TIMER = ".timer";

    private final Page page;

    public Stopwatch(Page page) {
        this.page = page;
    }

    public String timerText() {
        return page.locator(TIMER).first().textContent().trim();
    }
}
