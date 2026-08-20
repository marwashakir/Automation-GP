package org.example.tests;

import org.example.driver.DriverFactory;
import org.example.pages.DashboardPage;
import org.example.pages.LoginPage;
import org.example.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(priority = 1)
    public void testCase1_ValidLogin() {

        logger.info("Executing Test Case #1: Login with valid credentials");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.enterUsername(
                JsonDataReader.getData("validUser", "username")
        );

        loginPage.enterPassword(
                JsonDataReader.getData("validUser", "password")
        );

        loginPage.clickLogin();

        DashboardPage dashboardPage =
                new DashboardPage(DriverFactory.getDriver());

        Assert.assertTrue(
                dashboardPage.getCurrentUrl().contains("/dashboard/index"),
                "User was not redirected to Dashboard"
        );

        Assert.assertEquals(
                dashboardPage.getHeaderTitle(),
                "Dashboard",
                "Dashboard title is incorrect"
        );
    }


    @Test(priority = 2)
    public void testCase2_InvalidLogin() {

        logger.info("Executing Test Case #2: Login with invalid credentials");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.enterUsername(
                JsonDataReader.getData("invalidUser", "username")
        );

        loginPage.enterPassword(
                JsonDataReader.getData("invalidUser", "password")
        );

        loginPage.clickLogin();

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Invalid credentials",
                "Invalid login error message is incorrect"
        );
    }


    @Test(priority = 3)
    public void testCase3_EmptyLogin() {

        logger.info("Executing Test Case #3: Login with empty fields");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.getRequiredErrorCount() >= 2,
                "Expected at least 2 Required validation messages"
        );
    }
}