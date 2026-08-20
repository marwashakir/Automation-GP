package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class DashboardPage extends BasePage {

    private final By header = By.xpath("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]");
    private final By footerLink = By.xpath("//a[contains(text(),'OrangeHRM, Inc')]");
    private final By footerContainer = By.xpath("//div[contains(@class,'oxd-layout-footer')] | //p[contains(@class,'oxd-text--footer')]");
    private final By sidebarItems = By.xpath("//ul[@class='oxd-main-menu']//span");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return wait.until(d -> driver.findElement(header)).getText();
    }

    public String getFooterText() {
        scrollToElement(footerLink);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerContainer)).getText();
    }

    public void clickFooterLinkAndSwitchTab() {
        String originalWindow = driver.getWindowHandle();
        scrollToElement(footerLink);
        click(footerLink);

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }

    public List<String> getSidebarMenuText() {
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(sidebarItems));
        List<String> textList = new ArrayList<>();
        for (WebElement el : elements) {
            textList.add(el.getText());
        }
        return textList;
    }
}