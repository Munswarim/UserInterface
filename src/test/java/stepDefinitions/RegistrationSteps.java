package stepDefinitions;

import java.util.List;

import enums.Interest;
import io.cucumber.java.en.When;
import models.UserInfo;
import utils.FileUtils;
import utils.RandomDataGenerator;

public class RegistrationSteps {

    @When("User submits valid login info")
    public void submitValidLoginDetails() {
        UserInfo userInfo = RandomDataGenerator.randomUser();
        TestContext.cardOnePage().addCredentialsAndClickNext(userInfo);
    }

    @When("User selects {int} random interests and uploads avatar")
    public void chooseRequiredRandomInterestsAndUploadAvatar(int interestCount) {
        List<Interest> interests = Interest.random(interestCount);
        TestContext.cardTwoPage().addProfileDetailsAndClickNext(interests, FileUtils.ensureDefaultAvatarExists());
    }
}
