package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends BasePage {

    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By employeeListTab = By.xpath("//a[text()='Employee List']");
    private final By addEmployeeTab = By.xpath("//a[text()='Add Employee']");
    private final By searchInput = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private final By searchButton = By.xpath("//button[@type='submit']");
    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.xpath("//button[@type='submit']");
    private final By requiredFieldError = By.xpath("//span[contains(@class,'oxd-input-field-error-message') and text()='Required']");
    private final By noRecordsFoundText = By.xpath("//span[text()='No Records Found']");
    private final By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPIM() {
        click(pimMenu);
    }

    public void navigateToEmployeeList() {
        click(employeeListTab);
    }

    public void navigateToAddEmployee() {
        click(addEmployeeTab);
    }

    public void searchEmployeeName(String name) {
        sendKeys(searchInput, name);
        click(searchButton);
    }

    public void enterEmployeeDetails(String firstName, String lastName) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
    }

    public void clickSave() {
        click(saveButton);
    }

    public boolean isRequiredErrorDisplayed() {
        return isDisplayed(requiredFieldError);
    }

    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(noRecordsFoundText);
    }

    public boolean areFirstNameAndLastNameDisplayed() {
        return isDisplayed(firstNameInput) && isDisplayed(lastNameInput);
    }

    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(personalDetailsHeader);
    }

    public boolean isEmployeeInTable(String name) {
        return isDisplayed(By.xpath("//div[@class='oxd-table-card']//div[contains(text(),'" + name + "')]"));
    }
}