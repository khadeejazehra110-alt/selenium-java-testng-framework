package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.CartAndCheckoutPage;
import com.khadeeja.qa.pages.InventoryPage;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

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
