package com.OpenMRS.TestCases;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.AttachmentsPage;
import com.OpenMRS.PageObjects.ConfirmPage;
import com.OpenMRS.PageObjects.DashBoardPage;
import com.OpenMRS.PageObjects.FindRecordPage;
import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.PatientDetailsPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.PageObjects.VisitPage;
import com.OpenMRS.base.BaseClass;

public class FindRecordPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoardPage;
    RegistrationPage registrationPage;
    ConfirmPage confirmPage;
    VisitPage visitPage;
    AttachmentsPage attachmentsPage;
    PatientDetailsPage patientDetailsPage;
    FindRecordPage findRecordPage;

    // ✅ Logger instance
    private static final Logger logger = LogManager.getLogger(FindRecordPageTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("===== Starting FindRecordPageTest =====");
        launchApp();
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: FindRecordPageTest =====");
       // driver.quit();
    }

    @Test
    public void verifyPatientDeletedFlow() throws InterruptedException {
        logger.info("---- Test Started: verifyPatientDeletedFlow ----");

        // Login
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);
        loginPage.login(user, pass);
        logger.info("Login action performed.");
        dashBoardPage = loginPage.clickOnLogin();
        logger.info("Navigated to Dashboard page.");

        // Register a new patient
        registrationPage = dashBoardPage.clickRegisterPatient();
        logger.info("Navigated to Register Patient page.");
        registrationPage.enterDemographics("Test", "X", "DeleteMe", "Male", "10", "July", "1990");
        registrationPage.enterContactInfo("12 Street", "Chennai", "TN", "India", "600002", "9998887777");
        registrationPage.enterRelationship("Sibling", "Sam");
        logger.info("Entered patient details.");

        confirmPage = registrationPage.clickSubmit();
        confirmPage.clickOnStartVisit();
        visitPage = confirmPage.clickOnConfirm();
        logger.info("Patient registration and visit started.");

        // Navigate to attachments and upload
        attachmentsPage = visitPage.clickOnAttachments();
        String filePath = System.getProperty("user.dir") + "\\testData\\Screenshot 2024-09-30 120634.png";

        File file = new File(filePath);
        if (!file.exists()) {
            logger.error("❌ Test data file not found at: " + filePath);
            throw new RuntimeException("Test data file not found at: " + filePath);
        } else {
            logger.info("✅ File exists, proceeding with upload: " + filePath);
        }

        attachmentsPage.uploadAttachmentUsingRobot(filePath, "Test Upload");
        logger.info("Attachment uploaded successfully.");

        // Go to patient details
        patientDetailsPage = attachmentsPage.clickOnPatientName();
        logger.info("Navigated to Patient Details page.");

        // Verify attachment exists
        Assert.assertTrue(patientDetailsPage.isAttachmentPresent(), "Attachment was not found!");
        logger.info("Verified attachment is present.");

        // Verify recent visit entry with today's date and tag
        Assert.assertTrue(patientDetailsPage.isRecentVisitWithAttachmentPresent(),
                "Recent visit with Attachment Upload not found!");
        logger.info("Verified recent visit entry with attachment.");

        // End the visit
        patientDetailsPage.clickEndVisit();
        logger.info("Visit ended successfully.");

        // Delete patient record
        findRecordPage = patientDetailsPage.deletePatient("Test automation cleanup");
        logger.info("Deleted patient record.");

        boolean isDeleted = findRecordPage.isPatientDeleted("DeleteMe");
        Assert.assertTrue(isDeleted, "Patient still exists in records after deletion!");
        logger.info("Verified patient deletion successfully.");

        logger.info("---- Test Finished: verifyPatientDeletedFlow ----");
    }
}
