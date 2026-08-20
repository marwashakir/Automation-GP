package org.example.tests;

import org.example.driver.DriverFactory;
import org.example.pages.DashboardPage;
import org.example.pages.LoginPage;
import org.example.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class UIAndNavigationTests extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod
    public void login() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.enterUsername(JsonDataReader.getData("validUser", "username"));
        loginPage.enterPassword(JsonDataReader.getData("validUser", "password"));
        loginPage.clickLogin();
        dashboardPage = new DashboardPage(DriverFactory.getDriver());
    }

    @Test(priority = 10)
    public void testCase10_VerifyFooterBrandingLink() {
        logger.info("Executing Test Case #10: Verify footer link");
        Assert.assertTrue(dashboardPage.getFooterText().contains("OrangeHRM, Inc"));
        dashboardPage.clickFooterLinkAndSwitchTab();
        Assert.assertTrue(dashboardPage.getCurrentUrl().contains("orangehrm.com"));
    }

    @Test(priority = 11)
    public void testCase11_VerifySidebarMenuUI() {
        logger.info("Executing Test Case #11: Verify sidebar menu");
        List<String> expectedItems = List.of(
                "Admin", "PIM", "Leave", "Time", "Recruitment",
                "My Info", "Performance", "Dashboard", "Directory"
        );
        List<String> actualItems = dashboardPage.getSidebarMenuText();

        for (String item : expectedItems) {
            Assert.assertTrue(actualItems.contains(item), "Sidebar item missing: " + item);
        }
    }
}