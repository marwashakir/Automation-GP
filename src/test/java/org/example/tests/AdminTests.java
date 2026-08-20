package org.example.tests;

import org.example.driver.DriverFactory;
import org.example.pages.AdminPage;
import org.example.pages.LoginPage;
import org.example.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTests extends BaseTest {

    @Test(priority = 9)
    public void testCase9_VerifyAdminAddUserPage() {
        logger.info("Executing Test Case #9: Verify Admin > Add User page");
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.enterUsername(JsonDataReader.getData("validUser", "username"));
        loginPage.enterPassword(JsonDataReader.getData("validUser", "password"));
        loginPage.clickLogin();

        AdminPage adminPage = new AdminPage(DriverFactory.getDriver());
        adminPage.navigateToAdmin();
        adminPage.navigateToUsers();
        adminPage.clickAddUser();

        Assert.assertTrue(adminPage.isAddUserFormComplete());
    }
}