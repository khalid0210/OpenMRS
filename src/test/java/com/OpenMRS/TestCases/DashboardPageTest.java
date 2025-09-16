package com.OpenMRS.TestCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.DashBoardPage;
import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.base.BaseClass;

public class DashboardPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoard;
    RegistrationPage register;

    // ✅ Logger instance
    private static final Logger logger = LogManager.getLogger(DashboardPageTest.class);

    @BeforeClass
    public void setup() {
        logger.info("===== Starting DashboardPageTest =====");
        launchApp();
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: DashboardPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyDashBoard() {
        logger.info("---- Test Started: verifyDashBoard ----");

        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);

        // Perform login
        loginPage.login(user, pass);
        logger.info("Login action performed.");

        // Click on Login to navigate to Dashboard
        dashBoard = loginPage.clickOnLogin();
        logger.info("Navigated to Dashboard page.");

        // Click on Register Patient
        register = dashBoard.clickRegisterPatient();
        logger.info("Navigated to Register Patient page.");

        logger.info("---- Test Finished: verifyDashBoard ----");
    }
}
