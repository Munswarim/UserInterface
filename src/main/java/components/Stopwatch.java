package components;

import com.microsoft.playwright.Page;

public class Stopwatch extends BaseComponent {

    private static final String TIMER = ".timer";

    public Stopwatch(Page page) {
        super(page);
    }

    public String timerText() {
        String text = page.locator(TIMER).textContent();
        return text != null ? text.trim() : "";
    }
}
