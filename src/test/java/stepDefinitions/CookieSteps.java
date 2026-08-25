package stepDefinitions;

import org.testng.Assert;

import components.CookiesPopup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CookieSteps {

    @When("User accepts cookies")
    public void acceptCookies() {
        CookiesPopup cookiesPopup = TestContext.cardOnePage().cookiesPopup();
        cookiesPopup.waitUntilDisplayed();
        Assert.assertTrue(cookiesPopup.isDisplayed(), "Cookies popup should be displayed");
        cookiesPopup.clickNotReallyButton();
    }

    @Then("Cookies popup is closed")
    public void cookiesPopupIsClosed() {
        Assert.assertTrue(TestContext.cardOnePage().cookiesPopup().isClosed(), "Cookies popup should be closed");
    }
}
