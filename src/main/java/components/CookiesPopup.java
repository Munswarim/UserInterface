package components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CookiesPopup {

    private static final String POPUP = ".cookies";
    private static final String BUTTONS = ".cookies button";

    private static final String NOT_REALLY_NO = "Not really, no";

    private final Page page;

    public CookiesPopup(Page page) {
        this.page = page;
    }

    public boolean isDisplayed() {
        return page.locator(POPUP).isVisible();
    }

    public void waitUntilDisplayed() {
        page.locator(POPUP)
            .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void accept() {
        page.locator(BUTTONS)
            .filter(new Locator.FilterOptions().setHasText(NOT_REALLY_NO))
            .click();
        page.locator(POPUP)
            .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    public boolean isClosed() {
        return page.locator(POPUP).isHidden();
    }
}
