package stepDefinitions;

import org.testng.Assert;

import components.HelpForm;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HelpFormSteps {

    @When("User hides help form")
    public void hideHelpForm() {
        HelpForm helpForm = TestContext.cardOnePage().helpForm();
        Assert.assertTrue(helpForm.isDisplayed(), "Help form should be displayed");
        helpForm.hide();
    }

    @Then("Help form content is hidden")
    public void helpFormContentIsHidden() {
        Assert.assertTrue(TestContext.cardOnePage().helpForm().isContentHidden(), "Help form content should be hidden");
    }
}
