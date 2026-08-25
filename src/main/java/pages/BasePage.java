package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected Locator locator(String selector) {
        return page.locator(selector);
    }

    protected void waitForVisible(String selector) {
        locator(selector).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    protected void waitForHidden(String selector) {
        locator(selector).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    protected boolean isVisible(String selector) {
        Locator locator = locator(selector);
        return locator.count() > 0 && locator.first().isVisible();
    }

    protected String textOf(String selector) {
        String text = locator(selector).first().textContent();
        return text != null ? text.trim() : "";
    }

    public abstract boolean isOpened();
}
