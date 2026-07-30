package stepDefinitions;

import io.cucumber.java.en.Then;

import org.testng.Assert;

public class TimerSteps {

    @Then("Timer starts from {string}")
    public void timerStartsFrom(String expectedPrefix) {
        if (TestContext.homePage().isOpened()) {
            TestContext.homePage().startGame();
        }
        Assert.assertTrue(
            TestContext.navigationBar().timerText().startsWith(expectedPrefix),
            "Timer should start with " + expectedPrefix + " but was " + TestContext.navigationBar().timerText()
        );
    }
}
