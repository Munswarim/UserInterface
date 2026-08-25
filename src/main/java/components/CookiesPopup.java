package components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class CookiesPopup extends BaseComponent {

    private static final String POPUP = ".cookies";
    private static final String BUTTONS = ".cookies button";

    private static final String NOT_REALLY_NO = "Not really, no";

    public CookiesPopup(Page page) {
        super(page);
    }

    public boolean isDisplayed() {
        return page.locator(POPUP).isVisible();
    }

    public void waitUntilDisplayed() {
        waitUntil(POPUP, WaitForSelectorState.VISIBLE);
    }

    public void clickNotReallyButton() {
        page.locator(BUTTONS)
            .filter(new Locator.FilterOptions().setHasText(NOT_REALLY_NO))
            .click();
        waitUntil(POPUP, WaitForSelectorState.HIDDEN);
    }

    public boolean isClosed() {
        return page.locator(POPUP).isHidden();
    }
}
