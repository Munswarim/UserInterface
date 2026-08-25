package components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class BaseComponent {

    protected final Page page;

    protected BaseComponent(Page page) {
        this.page = page;
    }

    protected void waitUntil(String selector, WaitForSelectorState state) {
        page.locator(selector)
            .waitFor(new Locator.WaitForOptions().setState(state));
    }
}
