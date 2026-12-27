package com.khadeeja.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage {
    private final WebDriver driver;
    private final By pageTitle = By.cssSelector(".title");
    private final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By sortDropdown = By.cssSelector(".product_sort_container");
    private final By itemPrices = By.cssSelector(".inventory_item_price");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void addBackpackToCart() {
        driver.findElement(addBackpackButton).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean hasCartBadge() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }

    public void sortByValue(String value) {
        new Select(driver.findElement(sortDropdown)).selectByValue(value);
    }

    public String getFirstItemPrice() {
        return driver.findElements(itemPrices).get(0).getText();
    }
}
