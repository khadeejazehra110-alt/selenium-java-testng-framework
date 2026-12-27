package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.CartAndCheckoutPage;
import com.khadeeja.qa.pages.InventoryPage;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(description = "Verify standard user can add a product to cart")
    public void standardUserCanAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartAndCheckoutPage cartPage = new CartAndCheckoutPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.openCart();
        Assert.assertEquals(cartPage.getFirstCartItemName(), "Sauce Labs Backpack");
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
}
