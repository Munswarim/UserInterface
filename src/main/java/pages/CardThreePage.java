package pages;

import com.microsoft.playwright.Page;

public class CardThreePage extends GamePage {

    private static final String FORM = ".personal-details";

    private static final String PAGINATION_TEXT = "3 / 4";

    public CardThreePage(Page page) {
        super(page, FORM, PAGINATION_TEXT);
    }
}
