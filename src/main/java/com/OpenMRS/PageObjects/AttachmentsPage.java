package com.OpenMRS.PageObjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class AttachmentsPage extends BaseClass {

    ActionDriver action = new ActionDriver();

    @FindBy(xpath = "//textarea[@placeholder='Enter a caption']")
    WebElement captionText;

    @FindBy(xpath = "//button[text()='Upload file']")
    WebElement uploadFile;

    @FindBy(xpath = "(//ul[@id='breadcrumbs']//li/a)[2]")
    WebElement patientName;

    public AttachmentsPage() {
        PageFactory.initElements(driver, this);
    }

    // Method for Robot-based file upload
    public void uploadAttachmentUsingRobot(String filePath, String caption) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement dropzone = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("visit-documents-dropzone")));
            dropzone.click();

            // Copy the file path to clipboard
            StringSelection selection = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

            // Use Robot to paste path and press Enter
            Robot robot = new Robot();
            robot.delay(2000);

            // Press CTRL+V
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            robot.delay(1000);

            // Press Enter
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            // Enter caption
            action.type(captionText, caption);

            wait.until(ExpectedConditions.elementToBeClickable(uploadFile));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", uploadFile);

        } catch (AWTException e) {
            e.printStackTrace();
        }
    }

    public PatientDetailsPage clickOnPatientName() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", patientName);
        return new PatientDetailsPage();
    }
}
