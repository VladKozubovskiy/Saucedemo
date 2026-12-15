package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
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
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        loginPage.login(user);

        softly.assertThat(loginPage.errorMsgVisible()).isTrue();
        softly.assertThat(expectedError).isEqualTo(loginPage.getErrorMsgText());
        softly.assertAll();
    }

    @Test
    @Story("Успешный вход пользователя")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Успешная авторизация с валидными данными")
    public void correctLogin() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        softly.assertThat(productsPage.pageTitleVisible()).isTrue();
        softly.assertThat(PRODUCTS.getDisplayName()).isEqualTo(productsPage.getTitleText());
        softly.assertThat(productsPage.getCurrentUrl()).isEqualTo("https://www.saucedemo.com/inventory.html");
        softly.assertThat(productsPage.getCurrentUrl().contains("inventory.html")).isTrue();
        softly.assertAll();
    }
}
