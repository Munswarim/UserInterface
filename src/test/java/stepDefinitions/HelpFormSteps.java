package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

public class HelpFormSteps {

    @When("User hides help form")
    public void hideHelpForm() {
        if (TestContext.homePage().isOpened()) {
            TestContext.homePage().startGame();
        }
        Assert.assertTrue(TestContext.helpForm().isDisplayed(), "Help form should be displayed");
        TestContext.helpForm().hide();
    }

    @Then("Help form content is hidden")
    public void helpFormContentIsHidden() {
        Assert.assertTrue(TestContext.helpForm().isContentHidden(), "Help form content should be hidden");
    }
}
