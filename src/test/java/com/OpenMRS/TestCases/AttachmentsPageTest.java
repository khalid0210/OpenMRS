package com.OpenMRS.TestCases;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.AttachmentsPage;
import com.OpenMRS.PageObjects.ConfirmPage;
import com.OpenMRS.PageObjects.DashBoardPage;
import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.PatientDetailsPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.PageObjects.VisitPage;
import com.OpenMRS.base.BaseClass;

public class AttachmentsPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoardPage;
    RegistrationPage registrationPage;
    ConfirmPage confirmPage;
    VisitPage visitPage;
    AttachmentsPage attachmentsPage;
    PatientDetailsPage patientDetailsPage;

    // ✅ Create Logger for this Test class
    private static final Logger logger = LogManager.getLogger(AttachmentsPageTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("===== Starting AttachmentsPageTest =====");
        launchApp();
        loginPage = new LoginPage();
        logger.info("Application launched successfully.");
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: AttachmentsPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyUploadAttachment() throws InterruptedException {
        logger.info("---- Test Started: verifyUploadAttachment ----");

        // Login
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);
        loginPage.login(user, pass);
        dashBoardPage = loginPage.clickOnLogin();
        logger.info("Login successful, navigated to Dashboard.");

        // Register a patient
        logger.info("Registering a new patient...");
        registrationPage = dashBoardPage.clickRegisterPatient();
        registrationPage.enterDemographics("John", "M", "Doe", "Male", "15", "June", "1995");
        registrationPage.enterContactInfo("123 Street", "Chennai", "TN", "India", "600001", "9876543210");
        registrationPage.enterRelationship("Parent", "David");
        logger.info("Patient details entered successfully.");

        confirmPage = registrationPage.clickSubmit();
        confirmPage.clickOnStartVisit();
        visitPage = confirmPage.clickOnConfirm();
        logger.info("Patient registered and visit started.");

        // Navigate to Attachments page
        attachmentsPage = visitPage.clickOnAttachments();
        logger.info("Navigated to Attachments page.");

        // ✅ Get file path from project folder
        String filePath = System.getProperty("user.dir") + "\\testData\\Screenshot 2024-09-30 120634.png";

        // ✅ Verify file exists before uploading
        File file = new File(filePath);
        if (!file.exists()) {
            logger.error("❌ Test data file not found at: " + filePath);
            throw new RuntimeException("❌ Test data file not found at: " + filePath);
        } else {
            logger.info("✅ File exists, proceeding with upload: " + filePath);
        }

        // Upload file using Robot
        logger.info("Uploading file: " + filePath);
        attachmentsPage.uploadAttachmentUsingRobot(filePath, "Test Upload");
        logger.info("File uploaded successfully.");

        // Go back to Patient Details Page
        patientDetailsPage = attachmentsPage.clickOnPatientName();
        logger.info("Navigated back to Patient Details Page.");

        logger.info("---- Test Finished: verifyUploadAttachment ----");
    }
}
