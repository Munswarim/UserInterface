package pages;

import com.microsoft.playwright.Page;

public class CardThreePage extends BasePage {

    private static final String FORM = ".personal-details";
    private static final String PAGE_INDICATOR = ".personal-details .page-indicator";

    private static final String PAGINATION_TEXT = "3 / 4";

    public CardThreePage(Page page) {
        super(page);
    }

    public boolean isOpened() {
        return isVisible(FORM) && textOf(PAGE_INDICATOR).equals(PAGINATION_TEXT);
    }
}
