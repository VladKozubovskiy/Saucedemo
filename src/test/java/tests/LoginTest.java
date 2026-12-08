package tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import user.UserFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
  /*  @ParameterizedTest(name = "Проверка входа: логин {0}")
    @CsvSource({"locked_out_user, secret_sauce,'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce,'Epic sadface: Username and password do not match any user in this service' ",
            " '' ,standard_user, 'Epic sadface: Username is required'",
            "problem_user,'' ,  'Epic sadface: Password is required'"})
    public void loginUserEntrance(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }*/

    @Test
   // @Disabled
    public void correctLogin() {
        loginPage.open();//48мин
        loginPage.login(UserFactory.withAdminPermission());
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }


}
