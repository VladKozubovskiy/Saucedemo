package tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    @ParameterizedTest(name = "Проверка входа: логин {0}")
    @CsvSource({"locked_out_user, secret_sauce,'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce,'Epic sadface: Username and password do not match any user in this service' ",
            " '' ,standard_user, 'Epic sadface: Username is required'",
            "problem_user,'' ,  'Epic sadface: Password is required'"})
    public void loginUserEntrance(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }

    @Test
    @Disabled
    public void correctLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
        assertEquals(productsPage.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }

    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @Test
    @DisplayName("Добавление товара в корзину.")
    public void addToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
        loginPage.addToCart();
        assertEquals(productsPage.checkCounterColor(), "rgba(226, 35, 26, 1)");
        loginPage.onCartClick();
        assertEquals(loginPage.products(), "1");
        assertEquals(1, productsPage.getCartCounterValue(),
                "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    public void addTwoProductsToCart() throws InterruptedException {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        Thread.sleep(3000);
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(3, productsPage.getCartCounterValue(), "Счетчик добавленных товаров в корзину работает некорректно");
        loginPage.onCartClick();
        assertEquals("rgba(61, 220, 145, 1)", cartPage.checkCheckoutButtonColor(), "цвет кнопки Checkout не совпадает");
        assertTrue(cartPage.getProductsNames().equals(goodsList));
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
    }
}
