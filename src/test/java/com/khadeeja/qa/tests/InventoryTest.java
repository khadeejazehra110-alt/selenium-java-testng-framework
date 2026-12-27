package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.InventoryPage;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @Test(description = "Verify standard user lands on Products catalog after login")
    public void standardUserLandsOnProductsCatalog() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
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
}
