package com.OpenMRS.TestCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.ConfirmPage;
import com.OpenMRS.PageObjects.DashBoardPage;
import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.PageObjects.VisitPage;
import com.OpenMRS.base.BaseClass;

public class ConfirmPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoardPage;
    RegistrationPage registrationPage;
    ConfirmPage confirmPage;
    VisitPage visitPage;

    // ✅ Logger instance
    private static final Logger logger = LogManager.getLogger(ConfirmPageTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("===== Starting ConfirmPageTest =====");
        launchApp(); // launch browser and app
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: ConfirmPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyStartVisitClick() throws InterruptedException {
        logger.info("---- Test Started: verifyStartVisitClick ----");

        // Login
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);
        loginPage.login(user, pass);
        dashBoardPage = loginPage.clickOnLogin();
        logger.info("Login successful, navigated to Dashboard.");

        // Navigate to Register Patient page
        registrationPage = dashBoardPage.clickRegisterPatient();
        logger.info("Navigated to Register Patient page.");

        // Enter patient details
        logger.info("Entering patient demographics...");
        registrationPage.enterDemographics("John", "M", "Doe", "Male", "15", "June", "1995");
        registrationPage.enterContactInfo("123 Street", "Chennai", "TN", "India", "600001", "9876543210");
        registrationPage.enterRelationship("Parent", "David");
        logger.info("Patient details entered successfully.");

        // Submit registration and start visit
        confirmPage = registrationPage.clickSubmit();
        logger.info("Clicked Submit on registration page.");
        confirmPage.clickOnStartVisit();
        logger.info("Clicked Start Visit.");
        visitPage = confirmPage.clickOnConfirm();
        logger.info("Clicked Confirm to start the visit.");

        logger.info("---- Test Finished: verifyStartVisitClick ----");
    }
}
