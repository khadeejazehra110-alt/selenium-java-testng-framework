package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.CartAndCheckoutPage;
import com.khadeeja.qa.pages.InventoryPage;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoTest extends BaseTest {

    @Test(description = "Verify standard user can log in and add a product to cart")
    public void standardUserCanLoginAndAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.openCart();
        Assert.assertEquals(cartPage.getFirstCartItemName(), "Sauce Labs Backpack");
    }

    @Test(description = "Verify locked-out user sees authentication error message")
    public void lockedOutUserSeesAuthenticationError() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Sorry, this user has been locked out."),
                "Expected locked-out error banner to be displayed"
        );
    }

    @Test(description = "Verify invalid password shows credentials mismatch error")
    public void invalidPasswordShowsCredentialsError() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Username and password do not match"),
                "Expected invalid credentials error message"
        );
    }

    @Test(description = "Verify user can remove an item from the shopping cart")
    public void userCanRemoveItemFromCart() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        cartPage.removeBackpack();
        Assert.assertEquals(cartPage.getCartItemCount(), 0);
        Assert.assertFalse(inventoryPage.hasCartBadge());
    }

    @Test(description = "Verify products can be sorted from low to high price")
    public void userCanSortProductsLowToHigh() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.sortByValue("lohi");

        Assert.assertEquals(inventoryPage.getFirstItemPrice(), "$7.99");
    }

    @Test(description = "Verify user can complete end-to-end checkout flow")
    public void userCanCompleteEndToEndCheckout() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        cartPage.proceedToCheckout("Khadeeja", "Zehra", "560001");
        cartPage.finishOrder();

        Assert.assertEquals(cartPage.getOrderConfirmationHeader(), "Thank you for your order!");
    }
}
