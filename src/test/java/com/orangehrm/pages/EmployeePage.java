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

public class EmployeePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListMenu;

    @FindBy(css = "button.oxd-button--secondary[type='button']")
    private WebElement addEmployeeButton;

    @FindBy(css = "input.oxd-input--active[placeholder='First Name']")
    private WebElement firstNameInput;

    @FindBy(css = "input.oxd-input--active[placeholder='Last Name']")
    private WebElement lastNameInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(css = ".oxd-input-group .oxd-input")
    private WebElement searchInput;

    public EmployeePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void goToEmployeeList() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(employeeListMenu)).click();
        wait.until(ExpectedConditions.urlContains("/pim/viewEmployeeList"));
    }

    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton)).click();
        wait.until(ExpectedConditions.urlContains("/pim/addEmployee"));
    }

    public void fillEmployeeForm(String firstName, String lastName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    public void saveEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean isEmployeeListLoaded() {
        return driver.getCurrentUrl().contains("/pim/viewEmployeeList");
    }

    public boolean isAddEmployeePageLoaded() {
        return driver.getCurrentUrl().contains("/pim/addEmployee");
    }

    public boolean isEmployeeSaved() {
        try {
            wait.until(ExpectedConditions.urlContains("/pim/viewPersonalDetails"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public int getEmployeeCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-table-body .oxd-table-row")
            ));
            List<WebElement> rows = driver.findElements(
                By.cssSelector(".oxd-table-body .oxd-table-row")
            );
            return rows.size();
        } catch (Exception e) {
            return 0;
        }
    }
}