package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

public class CookieSteps {

    @When("User accepts cookies")
    public void acceptCookies() {
        if (TestContext.homePage().isOpened()) {
            TestContext.homePage().startGame();
        }
        TestContext.cookiesPopup().waitUntilDisplayed();
        Assert.assertTrue(TestContext.cookiesPopup().isDisplayed(), "Cookies popup should be displayed");
        TestContext.cookiesPopup().accept();
    }

    @Then("Cookies popup is closed")
    public void cookiesPopupIsClosed() {
        Assert.assertTrue(TestContext.cookiesPopup().isClosed(), "Cookies popup should be closed");
    }
}
