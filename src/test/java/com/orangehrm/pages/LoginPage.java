package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isErrorDisplayed() {
        try {
            // Espera que aparezca cualquiera de los dos tipos de error
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-alert-content-text, .oxd-input-field-error-message")
            ));
            List<WebElement> errors = driver.findElements(
                By.cssSelector(".oxd-alert-content-text, .oxd-input-field-error-message")
            );
            return !errors.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            // Primero intenta el error de credenciales inválidas
            List<WebElement> alertErrors = driver.findElements(
                By.cssSelector(".oxd-alert-content-text")
            );
            if (!alertErrors.isEmpty()) {
                return alertErrors.get(0).getText();
            }
            // Si no, retorna el error de campo vacío
            List<WebElement> fieldErrors = driver.findElements(
                By.cssSelector(".oxd-input-field-error-message")
            );
            if (!fieldErrors.isEmpty()) {
                return fieldErrors.get(0).getText();
            }
        } catch (Exception e) {
            return "";
        }
        return "";
    }
}