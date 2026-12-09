package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import user.UserFactory;
import user.User;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    static Stream<Arguments> negativeLoginData() {
        return Stream.of(
                Arguments.of(UserFactory.withLockedUserPermission(),
                        "Epic sadface: Sorry, this user has been locked out."),
                Arguments.of(UserFactory.withInvalidCasePermission(),
                        "Epic sadface: Username and password do not match any user in this service"),

                Arguments.of(UserFactory.withEmptyUsernamePermission(), "Epic sadface: Username is required"),
                Arguments.of(UserFactory.withEmptyPasswordPermission(), "Epic sadface: Password is required")
        );
    }

    @ParameterizedTest(name = "Проверка входа: {0}")
    @MethodSource("negativeLoginData")

    public void loginUserEntrance(User user, String expectedError) {
        loginPage.open();
        loginPage.login(user);
        assertTrue(loginPage.errorMsgVisible());
        assertEquals(expectedError, loginPage.getErrorMsgText());
    }

    @Test
    //@Disabled
    public void correctLogin() {
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText());
        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }
}
