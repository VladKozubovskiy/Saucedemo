package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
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

@Epic("Авторизация и доступ")
@Feature("Вход в систему")
@Owner("Kozubovskiy Vladislav @Krak")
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

    @Story("Ошибка при входе в систему")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest(name = "Проверка входа: {0}")
    @MethodSource("negativeLoginData")
    public void loginUserEntrance(User user, String expectedError) {
        loginPage.open();
        loginPage.login(user);
        assertTrue(loginPage.errorMsgVisible());
        assertEquals(expectedError, loginPage.getErrorMsgText());
    }

    @Test
    @Story("Успешный вход пользователя")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Успешная авторизация с валидными данными")
    public void correctLogin() {
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText());
        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }
}
