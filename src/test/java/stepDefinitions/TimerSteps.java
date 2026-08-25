package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;

public class TimerSteps {

    @Then("Timer starts from {string}")
    public void timerStartsFrom(String expectedStartTime) {
        String actualStartTime = TestContext.cardOnePage().stopwatch().timerText();
        Assert.assertEquals(actualStartTime, expectedStartTime,
            "Timer started from %s instead of %s".formatted(actualStartTime, expectedStartTime));
    }
}
