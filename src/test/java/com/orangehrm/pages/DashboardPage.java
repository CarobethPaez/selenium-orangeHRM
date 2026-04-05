package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageTitle;

    @FindBy(css = ".oxd-userdropdown-name")
    private WebElement userDropdown;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        try {
            // Espera que la URL cambie a dashboard o index (ambas son válidas post-login)
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/dashboard"),
                ExpectedConditions.urlContains("/index")
            ));
            // Además verifica que el dropdown del usuario esté visible
            wait.until(ExpectedConditions.visibilityOf(userDropdown));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getLoggedInUsername() {
        return userDropdown.getText();
    }
}