package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    private final By adminMenu = By.xpath("//span[text()='Admin']");
    private final By userManagementTab = By.xpath("//span[contains(text(),'User Management')]");
    private final By usersSubOption = By.xpath("//a[text()='Users']");
    private final By addButton = By.xpath("//button[contains(.,'Add')]");

    private final By userRoleDropdown = By.xpath("//label[text()='User Role']/parent::div/following-sibling::div");
    private final By employeeNameInput = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private final By usernameInput = By.xpath("//label[text()='Username']/parent::div/following-sibling::div//input");
    private final By passwordInput = By.xpath("//label[text()='Password']/parent::div/following-sibling::div//input");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToAdmin() {
        click(adminMenu);
    }

    public void navigateToUsers() {
        click(userManagementTab);
        click(usersSubOption);
    }

    public void clickAddUser() {
        click(addButton);
    }

    public boolean isAddUserFormComplete() {
        return isDisplayed(userRoleDropdown) &&
                isDisplayed(employeeNameInput) &&
                isDisplayed(usernameInput) &&
                isDisplayed(passwordInput);
    }
}