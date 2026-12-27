package com.khadeeja.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartAndCheckoutPage {
    private final WebDriver driver;
    private final By cartItemName = By.cssSelector(".inventory_item_name");
    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private final By checkoutButton = By.id("checkout");
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.cssSelector(".complete-header");

    public CartAndCheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getFirstCartItemName() {
        return driver.findElement(cartItemName).getText();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItemName).size();
    }

    public void removeBackpack() {
        driver.findElement(removeBackpackButton).click();
    }

    public void proceedToCheckout(String firstName, String lastName, String postalCode) {
        driver.findElement(checkoutButton).click();
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(postalCodeInput).sendKeys(postalCode);
        driver.findElement(continueButton).click();
    }

    public void finishOrder() {
        driver.findElement(finishButton).click();
    }

    public String getOrderConfirmationHeader() {
        return driver.findElement(completeHeader).getText();
    }
}
