package org.example.tests;

import org.example.driver.DriverFactory;
import org.example.pages.LoginPage;
import org.example.pages.PIMPage;
import org.example.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PIMTests extends BaseTest {

    private PIMPage pimPage;

    @BeforeMethod
    public void loginAndNavigate() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.enterUsername(JsonDataReader.getData("validUser", "username"));
        loginPage.enterPassword(JsonDataReader.getData("validUser", "password"));
        loginPage.clickLogin();
        pimPage = new PIMPage(DriverFactory.getDriver());
    }

    @Test(priority = 4)
    public void testCase4_SearchEmployee() {
        logger.info("Executing Test Case #4: Search for an employee");
        pimPage.navigateToPIM();
        pimPage.navigateToEmployeeList();
        pimPage.searchEmployeeName("m");
        Assert.assertTrue(pimPage.isEmployeeInTable("m"));
    }

    @Test(priority = 5)
    public void testCase5_SearchNonExistingEmployee() {
        logger.info("Executing Test Case #5: Search for non-existing employee");
        pimPage.navigateToPIM();
        pimPage.navigateToEmployeeList();
        pimPage.searchEmployeeName("InvalidEmployeeNameX999");
        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed());
    }

    @Test(priority = 6)
    public void testCase6_OpenAddEmployeePage() {
        logger.info("Executing Test Case #6: Open Add Employee page");
        pimPage.navigateToPIM();
        pimPage.navigateToAddEmployee();
        Assert.assertTrue(pimPage.getCurrentUrl().contains("/pim/addEmployee"));
        Assert.assertTrue(pimPage.areFirstNameAndLastNameDisplayed());
    }

    @Test(priority = 7)
    public void testCase7_AddEmployeeEmptyRequiredField() {
        logger.info("Executing Test Case #7: Add employee with empty required field");
        pimPage.navigateToPIM();
        pimPage.navigateToAddEmployee();
        pimPage.enterEmployeeDetails("", JsonDataReader.getData("employee", "lastName"));
        pimPage.clickSave();
        Assert.assertTrue(pimPage.isRequiredErrorDisplayed());
    }

    @Test(priority = 8)
    public void testCase8_AddEmployeeEndToEnd() {
        logger.info("Executing Test Case #8: End-to-end add employee");
        String fName = JsonDataReader.getData("employee", "firstName");
        String lName = JsonDataReader.getData("employee", "lastName");

        pimPage.navigateToPIM();
        pimPage.navigateToAddEmployee();
        pimPage.enterEmployeeDetails(fName, lName);
        pimPage.clickSave();

        Assert.assertTrue(pimPage.isPersonalDetailsDisplayed());

        pimPage.navigateToEmployeeList();
        pimPage.searchEmployeeName(fName + " " + lName);
        Assert.assertTrue(pimPage.isEmployeeInTable(fName));
    }
}