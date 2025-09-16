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
import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.PageObjects.PatientDetailsPage;
import com.OpenMRS.PageObjects.RegistrationPage;
import com.OpenMRS.PageObjects.VisitPage;
import com.OpenMRS.base.BaseClass;

public class PatientDetailsPageTest extends BaseClass {

    LoginPage loginPage;
    DashBoardPage dashBoardPage;
    RegistrationPage registrationPage;
    ConfirmPage confirmPage;
    VisitPage visitPage;
    AttachmentsPage attachmentsPage;
    PatientDetailsPage patientDetailsPage;

    private static final Logger logger = LogManager.getLogger(PatientDetailsPageTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("===== Starting PatientDetailsPageTest =====");
        launchApp();
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: PatientDetailsPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyPatientAttachmentAndVisitFlow() throws InterruptedException {
        logger.info("---- Test Started: verifyPatientAttachmentAndVisitFlow ----");

        // Login
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);
        loginPage.login(user, pass);
        logger.info("Login action performed.");
        dashBoardPage = loginPage.clickOnLogin();
        logger.info("Navigated to Dashboard page.");

        // Register new patient
        registrationPage = dashBoardPage.clickRegisterPatient();
        logger.info("Navigated to Register Patient page.");
        registrationPage.enterDemographics("John", "M", "Doe", "Male", "15", "June", "1995");
        registrationPage.enterContactInfo("123 Street", "Chennai", "TN", "India", "600001", "9876543210");
        registrationPage.enterRelationship("Parent", "David");
        logger.info("Patient demographic, contact, and relationship info entered.");

        confirmPage = registrationPage.clickSubmit();
        logger.info("Patient registration submitted.");
        confirmPage.clickOnStartVisit();
        logger.info("Started patient visit.");
        visitPage = confirmPage.clickOnConfirm();
        logger.info("Confirmed visit and navigated to Visit Page.");

        // Navigate to attachments and upload
        attachmentsPage = visitPage.clickOnAttachments();
        logger.info("Navigated to Attachments page.");

        String filePath = System.getProperty("user.dir") + "\\testData\\Screenshot 2024-09-30 120634.png";
        File file = new File(filePath);
        if (!file.exists()) {
            logger.error("Test data file not found at: " + filePath);
            throw new RuntimeException("❌ Test data file not found at: " + filePath);
        } else {
            logger.info("File exists, proceeding with upload: " + filePath);
        }

        attachmentsPage.uploadAttachmentUsingRobot(filePath, "Test Upload");
        logger.info("Attachment uploaded successfully.");

        // Go to patient details
        patientDetailsPage = attachmentsPage.clickOnPatientName();
        logger.info("Navigated to Patient Details page.");

        // Verify attachment exists
        Assert.assertTrue(patientDetailsPage.isAttachmentPresent(), "Attachment was not found!");
        logger.info("Attachment verification passed.");

        // Verify recent visit entry
        Assert.assertTrue(patientDetailsPage.isRecentVisitWithAttachmentPresent(),
                "Recent visit with Attachment Upload not found!");
        logger.info("Recent visit entry with attachment verified.");

        // End the visit
        patientDetailsPage.clickEndVisit();
        logger.info("Patient visit ended.");

        // Delete patient record
        patientDetailsPage.deletePatient("Test automation cleanup");
        logger.info("Patient record deleted successfully.");

        logger.info("---- Test Finished: verifyPatientAttachmentAndVisitFlow ----");
    }
}
