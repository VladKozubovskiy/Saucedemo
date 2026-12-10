package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(
                PropertyReader.getProperty("Saucedemo.user"),
                PropertyReader.getProperty("Saucedemo.password")
        );
    }

    public static User withLockedUserPermission() {
        return new User(
                PropertyReader.getProperty("Saucedemo.locked"),
                PropertyReader.getProperty("Saucedemo.password")
        );
    }

    public static User withInvalidCasePermission() {
        return new User(
                PropertyReader.getProperty("Saucedemo.invalid"),
                PropertyReader.getProperty("Saucedemo.password")
        );
    }

    public static User withEmptyUsernamePermission() {
        return new User("",
                PropertyReader.getProperty("Saucedemo.password")
        );
    }

    public static User withEmptyPasswordPermission() {
        return new User(
                PropertyReader.getProperty("Saucedemo.problem"), "");
    }
}
