package com.OpenMRS.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;

import com.OpenMRS.ActionDriver.ActionDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;  
    public static Properties prop;
    public static ActionDriver action = new ActionDriver();

    // Create logger instance for this class
    private static final Logger logger = LogManager.getLogger(BaseClass.class);

    // ==============================
    // Load config.properties
    // ==============================
    @BeforeTest
    public void loadConfig() {
        try {
            prop = new Properties();
            FileInputStream ip = new FileInputStream(
                    System.getProperty("user.dir") + "/config.properties");
            prop.load(ip);
            logger.info("Config file loaded successfully.");
            logger.info("Browser set to: " + prop.getProperty("browser"));
            logger.info("Application URL: " + prop.getProperty("url"));
        } catch (IOException e) {
            logger.error("Failed to load config.properties file!", e);
            throw new RuntimeException("Config.properties not found", e);
        }
    }

    // ==============================
    // Launch Browser before each test
    // ==============================
    public void launchApp() {
        String browserName = prop.getProperty("browser");
        String appUrl = prop.getProperty("url");

        logger.info("Launching browser: " + browserName);

        try {
            if (browserName.equalsIgnoreCase("chrome")) {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                logger.info("Chrome browser launched successfully.");
            } else if (browserName.equalsIgnoreCase("firefox")) {
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                logger.info("Firefox browser launched successfully.");
            } else if (browserName.equalsIgnoreCase("edge")) {
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                logger.info("Edge browser launched successfully.");
            } else {
                logger.error("Invalid browser in config.properties: " + browserName);
                throw new RuntimeException("Invalid browser in config.properties");
            }

            action.implicitWait(driver, 10);
            driver.manage().window().maximize();
            driver.get(appUrl);
            logger.info("Navigated to: " + appUrl);

        } catch (Exception e) {
            logger.error("Error occurred while launching the browser or navigating to the app.", e);
            throw e;
        }
    }
}
