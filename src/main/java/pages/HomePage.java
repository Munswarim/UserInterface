package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import config.Config;

public class HomePage extends BasePage {

    private static final String START_VIEW = ".start";
    private static final String START_LINK = ".start__link";
    private static final String WELCOME_TEXT = "Hi and welcome to User Inyerface";

    public HomePage(Page page) {
        super(page);
    }

    public void open() {
        page.navigate(Config.baseUrl());
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        waitForVisible(START_VIEW);
    }

    @Override
    public boolean isOpened() {
        return isVisible(START_VIEW) && page.textContent(START_VIEW).contains(WELCOME_TEXT);
    }

    public void clickHereToStart() {
        locator(START_LINK).click();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }
}
