package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CommonSteps {

    @Given("User navigates to homepage")
    public void openWelcomePage() {
        TestContext.homePage().open();
    }

    @Then("Welcome page is open")
    public void welcomePageIsOpen() {
        Assert.assertTrue(TestContext.homePage().isOpened(), "Welcome page should be open");
    }

    @When("User clicks the HERE link")
    public void clickHereLinkToStartGame() {
        TestContext.homePage().clickHereToStart();
    }

    @Then("Card {int} is open")
    public void cardIsOpen(int cardNumber) {
        boolean actual = switch (cardNumber) {
            case 1 -> TestContext.cardOnePage().isOpened();
            case 2 -> TestContext.cardTwoPage().isOpened();
            case 3 -> TestContext.cardThreePage().isOpened();
            default -> throw new IllegalArgumentException("Unsupported card number: " + cardNumber);
        };

        Assert.assertTrue(actual, "Card " + cardNumber + " should be open");
    }
}
