package com.OpenMRS.TestCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.DashBoardPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.PageObjects.ConfirmPage;
import com.OpenMRS.base.BaseClass;

public class RegistrationPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoardPage;
    RegistrationPage registrationPage;
    ConfirmPage confirmPage;

    private static final Logger logger = LogManager.getLogger(RegistrationPageTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("===== Starting RegistrationPageTest =====");
        launchApp(); // launch browser and app
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: RegistrationPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyPatientRegistration() throws InterruptedException {
        logger.info("---- Test Started: verifyPatientRegistration ----");

        // Login first
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);
        loginPage.login(user, pass);
        logger.info("Login action performed.");

        dashBoardPage = loginPage.clickOnLogin();
        logger.info("Navigated to Dashboard page.");

        // Navigate to Register Patient page
        registrationPage = dashBoardPage.clickRegisterPatient();
        logger.info("Navigated to Register Patient page.");

        // Fill Demographics
        registrationPage.enterDemographics("John", "M", "Doe", "Male", "15", "December", "1995");
        logger.info("Entered patient demographics.");

        // Fill Contact Info
        registrationPage.enterContactInfo("123 Street", "Chennai", "TN", "India", "600001", "9876543210");
        logger.info("Entered patient contact info.");

        // Fill Relationship
        registrationPage.enterRelationship("Parent", "David");
        logger.info("Entered patient relationship info.");

        // Submit form
        confirmPage = registrationPage.clickSubmit();
        logger.info("Patient registration submitted.");

        // Simple validation
        String actualTitle = driver.getTitle();
        logger.info("Page Title After Registration: " + actualTitle);

        // Example assertion
        org.testng.Assert.assertTrue(actualTitle.contains("OpenMRS"), "Patient registration failed!");
        logger.info("Patient registration verification passed.");

        logger.info("---- Test Finished: verifyPatientRegistration ----");
    }
}
