package stepDefinitions;

import com.microsoft.playwright.Page;

import pages.CardOnePage;
import pages.CardThreePage;
import pages.CardTwoPage;
import pages.HomePage;

public final class TestContext {

    private static HomePage homePage;
    private static CardOnePage cardOnePage;
    private static CardTwoPage cardTwoPage;
    private static CardThreePage cardThreePage;

    private TestContext() {
    }

    public static void init(Page page) {
        homePage = new HomePage(page);
        cardOnePage = new CardOnePage(page);
        cardTwoPage = new CardTwoPage(page);
        cardThreePage = new CardThreePage(page);
    }

    public static HomePage homePage() {
        return homePage;
    }

    public static CardOnePage cardOnePage() {
        return cardOnePage;
    }

    public static CardTwoPage cardTwoPage() {
        return cardTwoPage;
    }

    public static CardThreePage cardThreePage() {
        return cardThreePage;
    }
}
