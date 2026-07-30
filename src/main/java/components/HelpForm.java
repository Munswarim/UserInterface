package components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class HelpForm {

    private static final String FORM = ".help-form";
    private static final String HIDDEN_FORM = ".help-form.is-hidden";
    private static final String SEND_TO_BOTTOM_BUTTON = ".help-form__send-to-bottom-button";

    private final Page page;

    public HelpForm(Page page) {
        this.page = page;
    }

    public boolean isDisplayed() {
        return page.locator(FORM).isVisible();
    }

    public void hide() {
        page.locator(SEND_TO_BOTTOM_BUTTON).click();
        page.locator(HIDDEN_FORM)
            .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public boolean isContentHidden() {
        return page.locator(HIDDEN_FORM).isVisible();
    }
}
