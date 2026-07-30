package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import enums.EmailExtension;
import models.UserInfo;

public class CardOnePage extends BasePage {

    private static final String FORM = ".login-form";
    private static final String PAGE_INDICATOR = ".login-form .page-indicator";
    private static final String PASSWORD_INPUT = ".login-form input[placeholder='Choose Password']";
    private static final String EMAIL_NAME_INPUT = ".login-form input[placeholder='Your email']";
    private static final String EMAIL_DOMAIN_INPUT = ".login-form input[placeholder='Domain']";
    private static final String EMAIL_EXTENSION_DROPDOWN = ".login-form .dropdown__header";
    private static final String EMAIL_EXTENSION_ITEM = ".login-form .dropdown__list-item";
    private static final String TERMS_CHECKBOX = "#accept-terms-conditions";
    private static final String TERMS_CHECKBOX_BOX = "label[for='accept-terms-conditions'] .checkbox__box";
    private static final String NEXT_LINK = ".login-form .button--secondary";

    private static final String PAGINATION_TEXT = "1 / 4";
    private static final String NEXT = "Next";

    public CardOnePage(Page page) {
        super(page);
    }

    public boolean isOpened() {
        return isVisible(FORM) && textOf(PAGE_INDICATOR).equals(PAGINATION_TEXT);
    }

    public void completeLogin(UserInfo userInfo) {
        waitForVisible(FORM);
        locator(PASSWORD_INPUT).fill(userInfo.password());
        locator(EMAIL_NAME_INPUT).fill(userInfo.emailName());
        locator(EMAIL_DOMAIN_INPUT).fill(userInfo.emailDomain());
        selectEmailExtension(userInfo.emailExtension());
        acceptTerms();
        clickNext();
    }

    private void selectEmailExtension(EmailExtension extension) {
        locator(EMAIL_EXTENSION_DROPDOWN).click();
        locator(EMAIL_EXTENSION_ITEM)
            .filter(new Locator.FilterOptions().setHasText(extension.label()))
            .click();
    }

    private void acceptTerms() {
        if (locator(TERMS_CHECKBOX).isChecked()) {
            locator(TERMS_CHECKBOX_BOX).click();
        }
    }

    private void clickNext() {
        locator(NEXT_LINK)
            .filter(new Locator.FilterOptions().setHasText(NEXT))
            .click();
    }
}
