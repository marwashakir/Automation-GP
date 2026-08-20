package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By usernameInput =
            By.name("username");

    private final By passwordInput =
            By.name("password");

    private final By loginButton =
            By.xpath("//button[@type='submit']");

    private final By errorMessage =
            By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    private final By requiredMessages =
            By.xpath(
                    "//span[contains(@class,'oxd-input-field-error-message') and text()='Required']"
            );


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void enterUsername(String username) {

        sendKeys(usernameInput, username);
    }


    public void enterPassword(String password) {

        sendKeys(passwordInput, password);
    }


    public void clickLogin() {

        click(loginButton);
    }


    public String getErrorMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText();
    }


    public int getRequiredErrorCount() {

        wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        requiredMessages,
                        1
                )
        );

        return driver.findElements(requiredMessages).size();
    }
}