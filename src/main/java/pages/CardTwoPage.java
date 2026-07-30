package pages;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import enums.Interest;

import java.nio.file.Path;
import java.util.List;

public class CardTwoPage extends BasePage {

    private static final String FORM = ".avatar-and-interests";
    private static final String PAGE_INDICATOR = ".avatar-and-interests .page-indicator";
    private static final String UPLOAD_LINK = ".avatar-and-interests__upload-button";
    private static final String AVATAR_IMAGE = ".avatar-and-interests__avatar-image";
    private static final String NEXT_BUTTON = ".avatar-and-interests-page__buttons button";
    private static final String INTEREST_ITEM = ".avatar-and-interests__interests-list__item";
    private static final String CHECKBOX_BOX = ".checkbox__box";
    private static final String UNSELECT_ALL_BOX = "label[for='interest_unselectall'] .checkbox__box";

    private static final String PAGINATION_TEXT = "2 / 4";
    private static final String NEXT = "Next";

    public CardTwoPage(Page page) {
        super(page);
    }

    public boolean isOpened() {
        return isVisible(FORM) && textOf(PAGE_INDICATOR).equals(PAGINATION_TEXT);
    }

    public void completeProfile(List<Interest> interests, Path avatarImagePath) {
        waitForVisible(FORM);
        chooseInterests(interests);
        uploadAvatar(avatarImagePath);
        clickNext();
    }

    public void chooseInterests(List<Interest> interests) {
        locator(UNSELECT_ALL_BOX).click();
        interests.forEach(this::selectInterest);
    }

    public void uploadAvatar(Path avatarImagePath) {
        FileChooser fileChooser = page.waitForFileChooser(() -> locator(UPLOAD_LINK).click());
        fileChooser.setFiles(avatarImagePath);
        waitForVisible(AVATAR_IMAGE);
    }

    private void selectInterest(Interest interest) {
        locator(INTEREST_ITEM)
            .filter(new Locator.FilterOptions().setHasText(interest.label()))
            .locator(CHECKBOX_BOX)
            .click();
    }

    private void clickNext() {
        locator(NEXT_BUTTON)
            .filter(new Locator.FilterOptions().setHasText(NEXT))
            .click();
    }
}
