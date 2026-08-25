package components;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.BoundingBox;

public class HelpForm extends BaseComponent {

    private static final String FORM = ".help-form";
    private static final String FORM_TITLE = ".help-form__title";
    private static final String SEND_TO_BOTTOM_BUTTON = ".help-form__send-to-bottom-button";

    public HelpForm(Page page) {
        super(page);
    }

    public boolean isDisplayed() {
        return page.locator(FORM).isVisible();
    }

    public void hide() {
        page.locator(SEND_TO_BOTTOM_BUTTON).click();
        page.waitForCondition(this::isContentHidden);
    }

    public boolean isContentHidden() {
        BoundingBox boundingBox = page.locator(FORM_TITLE).boundingBox();
        return boundingBox.y > page.viewportSize().height;
    }
}
