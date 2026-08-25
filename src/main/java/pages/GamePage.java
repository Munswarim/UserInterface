package pages;

import java.util.Objects;

import com.microsoft.playwright.Page;

import components.CookiesPopup;
import components.HelpForm;
import components.Stopwatch;

public class GamePage extends BasePage {

    private static final String PAGE_INDICATOR = " .page-indicator";

    private final CookiesPopup COOKIES_POPUP;
    private final HelpForm HELP_FORM;
    private final Stopwatch STOPWATCH;

    protected static final String NEXT = "Next";

    private final String FORM;
    private final String PAGINATION_TEXT;

    public GamePage(Page page, String form, String paginationText) {
        super(page);
        this.FORM = form;
        this.PAGINATION_TEXT = paginationText;

        COOKIES_POPUP = new CookiesPopup(page);
        HELP_FORM = new HelpForm(page);
        STOPWATCH = new Stopwatch(page);
    }

    @Override
    public boolean isOpened() {
        return isVisible(FORM) &&
            Objects.equals(textOf(FORM + PAGE_INDICATOR), PAGINATION_TEXT);
    }

    public CookiesPopup cookiesPopup() {
        return COOKIES_POPUP;
    }

    public HelpForm helpForm() {
        return HELP_FORM;
    }

    public Stopwatch stopwatch() {
        return STOPWATCH;
    }
}
