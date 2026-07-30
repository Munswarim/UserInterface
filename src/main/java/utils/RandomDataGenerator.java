package utils;

import enums.EmailExtension;
import models.UserInfo;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class RandomDataGenerator {

    private static final int EMAIL_NAME_LENGTH = 8;
    private static final int EMAIL_DOMAIN_LENGTH = 6;
    private static final int PASSWORD_LENGTH = 8;

    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMERIC = "0123456789";
    private static final String SPECIAL = "!@#$%^&*";

    private static final String PASSWORD_CHARACTERS = UPPERCASE + LOWERCASE + NUMERIC + SPECIAL;

    private RandomDataGenerator() {
    }

    public static UserInfo randomUser() {
        String emailName = randomEmailName();
        String emailDomain = randomEmailDomain();
        EmailExtension emailExtension = EmailExtension.randomValid();
        String password = randomValidPassword(emailName);
        return new UserInfo(password, emailName, emailDomain, emailExtension);
    }

    public static String randomEmailName() {
        return "qa" + RandomStringUtils.randomAlphabetic(EMAIL_NAME_LENGTH).toLowerCase(Locale.ROOT);
    }

    public static String randomEmailDomain() {
        return RandomStringUtils.randomAlphabetic(EMAIL_DOMAIN_LENGTH).toLowerCase(Locale.ROOT);
    }

    public static String randomPassword() {
        List<Character> passwordCharacters = new ArrayList<>(PASSWORD_LENGTH);
        passwordCharacters.add(randomCharacter(UPPERCASE));
        passwordCharacters.add(randomCharacter(LOWERCASE));
        passwordCharacters.add(randomCharacter(NUMERIC));
        passwordCharacters.add(randomCharacter(SPECIAL));

        String remainingCharacters = RandomStringUtils
            .random(PASSWORD_LENGTH - passwordCharacters.size(), PASSWORD_CHARACTERS);
        remainingCharacters.chars().forEach(value -> passwordCharacters.add((char) value));

        Collections.shuffle(passwordCharacters);
        StringBuilder password = new StringBuilder(PASSWORD_LENGTH);
        passwordCharacters.forEach(password::append);
        return password.toString();
    }

    private static String randomValidPassword(String emailName) {
        return randomPassword() + emailName.charAt(0) + "1";
    }

    private static char randomCharacter(String characters) {
        return RandomStringUtils.random(1, characters).charAt(0);
    }
}
