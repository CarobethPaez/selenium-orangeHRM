package com.orangehrm.tests;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Login exitoso con credenciales válidas")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isLoaded(), "El dashboard no cargó correctamente");
    }

    @Test(description = "Login fallido con contraseña incorrecta")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("username"), "wrongpassword");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "El mensaje de error no se mostró");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(description = "Login fallido con usuario incorrecto")
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wronguser", ConfigReader.get("password"));

        Assert.assertTrue(loginPage.isErrorDisplayed(), "El mensaje de error no se mostró");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(description = "Login fallido con campos vacíos")
    public void testEmptyFields() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "El mensaje de error no se mostró");
    }
}