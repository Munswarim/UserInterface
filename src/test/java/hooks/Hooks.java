package hooks;

import java.io.ByteArrayInputStream;

import com.microsoft.playwright.Page;

import config.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import stepDefinitions.TestContext;
import utils.FileUtils;

public class Hooks {

    @Before
    public void setUp() {
        Page page = DriverFactory.createPage();
        TestContext.init(page);
        FileUtils.ensureDefaultAvatarExists();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = DriverFactory.getPage().screenshot(
                    new Page.ScreenshotOptions().setFullPage(true)
                );
                Allure.addAttachment(
                    "failure screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
                );
            }
        } finally {
            DriverFactory.close();
        }
    }
}
