package models;

import enums.EmailExtension;

public record UserInfo(
    String password,
    String emailName,
    String emailDomain,
    EmailExtension emailExtension
) {

}
