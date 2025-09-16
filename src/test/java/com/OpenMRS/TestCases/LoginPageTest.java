package com.OpenMRS.TestCases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.OpenMRS.PageObjects.LoginPage;
import com.OpenMRS.base.BaseClass;

public class LoginPageTest extends BaseClass {

    LoginPage loginPage;
    
    // ✅ Logger instance
    private static final Logger logger = LogManager.getLogger(LoginPageTest.class);

    @BeforeClass
    public void setup() {
        logger.info("===== Starting LoginPageTest =====");
        launchApp();
        logger.info("Application launched successfully.");
        loginPage = new LoginPage();
    }

    @AfterClass
    public void tearDown() {
        logger.info("===== Test Completed: LoginPageTest =====");
        //driver.quit();
    }

    @Test
    public void verifyLogin() {
        logger.info("---- Test Started: verifyLogin ----");
        String user = prop.getProperty("username");
        String pass = prop.getProperty("password");
        logger.info("Logging in with username: " + user);

        loginPage.login(user, pass);
        logger.info("Login action performed.");

        loginPage.clickOnLogin();
        logger.info("Clicked on Login button and navigated to Dashboard.");
        logger.info("---- Test Finished: verifyLogin ----");
    }

    @Test
    public void verifyTitle() {
        logger.info("---- Test Started: verifyTitle ----");
        String title = loginPage.getDashBoardTitle();
        logger.info("Dashboard page title retrieved: " + title);

        Assert.assertEquals(title, "Home");
        logger.info("Dashboard title verification passed.");
        logger.info("---- Test Finished: verifyTitle ----");
    }
}
