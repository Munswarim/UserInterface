package stepDefinitions;

import config.Config;
import enums.Interest;
import io.cucumber.java.en.When;
import models.UserInfo;
import utils.FileUtils;
import utils.RandomDataGenerator;

import java.util.List;

public class RegistrationSteps {

    @When("User submits valid login info")
    public void submitValidLoginDetails() {
        UserInfo userInfo = RandomDataGenerator.randomUser();
        TestContext.cardOnePage().completeLogin(userInfo);
    }

    @When("User selects {int} random interests and uploads avatar")
    public void chooseRequiredRandomInterestsAndUploadAvatar(int interestCount) {
        List<Interest> interests = Interest.random(interestCount);
        TestContext.cardTwoPage().completeProfile(interests, FileUtils.ensureDefaultAvatarExists());
    }
}
