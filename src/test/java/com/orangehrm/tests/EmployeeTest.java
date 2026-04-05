package com.orangehrm.tests;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.EmployeePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EmployeeTest extends BaseTest {

    private EmployeePage employeePage;

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isLoaded(), "Login fallido antes del test");

        employeePage = new EmployeePage(driver);
    }

    @Test(description = "Navegar al listado de empleados")
    public void testNavigateToEmployeeList() {
        employeePage.goToEmployeeList();
        Assert.assertTrue(employeePage.isEmployeeListLoaded(),
            "El listado de empleados no cargó");
    }

    @Test(description = "El listado de empleados tiene registros")
    public void testEmployeeListHasRecords() {
        employeePage.goToEmployeeList();
        int count = employeePage.getEmployeeCount();
        Assert.assertTrue(count > 0,
            "El listado de empleados está vacío");
    }

    @Test(description = "Navegar a la página de agregar empleado")
    public void testNavigateToAddEmployee() {
        employeePage.goToEmployeeList();
        employeePage.clickAddEmployee();
        Assert.assertTrue(employeePage.isAddEmployeePageLoaded(),
            "La página de agregar empleado no cargó");
    }

    @Test(description = "Agregar un nuevo empleado")
    public void testAddNewEmployee() {
        employeePage.goToEmployeeList();
        employeePage.clickAddEmployee();
        employeePage.fillEmployeeForm("Test", "Automation");
        employeePage.saveEmployee();
        Assert.assertTrue(employeePage.isEmployeeSaved(),
            "El empleado no fue guardado correctamente");
    }
}