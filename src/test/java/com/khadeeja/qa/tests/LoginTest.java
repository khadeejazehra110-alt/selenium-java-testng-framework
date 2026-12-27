package com.khadeeja.qa.tests;

import com.khadeeja.qa.base.BaseTest;
import com.khadeeja.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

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
}
