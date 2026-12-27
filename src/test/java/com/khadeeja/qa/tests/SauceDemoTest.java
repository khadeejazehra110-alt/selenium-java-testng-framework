package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.InventoryPage;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoTest extends BaseTest {

    @Test(description = "Verify standard user can log in and add a product to cart")
    public void standardUserCanLoginAndAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.openCart();
        Assert.assertEquals(inventoryPage.getFirstCartItemName(), "Sauce Labs Backpack");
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
}
