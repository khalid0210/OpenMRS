package com.OpenMRS.PageObjects;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class PatientDetailsPage extends BaseClass {

    ActionDriver action = new ActionDriver();

    // ================= LOCATORS =================

    // Attachments section (list of uploaded files)
    @FindBy(xpath = "//div[@id='att-fragment-dashboard-widget']//img")
    List<WebElement> attachmentsList;

    // Recent visits section
    @FindBy(xpath = "//div[@class='info-body']//visitbyencountertype//ul/li/a")
    List<WebElement> recentVisitDates;

    @FindBy(xpath = "//div[@class='info-body']//visitbyencountertype//ul/li/div[@class='tag ng-binding ng-scope']")
    List<WebElement> recentVisitTags;

    // End Visit button in RHS
    @FindBy(xpath = "//div[normalize-space(text())='End Visit']")
    WebElement endVisitBtn;
    
    @FindBy(xpath = "(//button[@class=\"confirm right\"])[5]")
    WebElement endVisitConfirm;
    
    // Do NOT cache deletePatient with @FindBy → handle dynamically
    // @FindBy(id = "org.openmrs.module.coreapps.deletePatient") WebElement deletePatient;
    
    // Elements inside delete modal
    @FindBy(id= "delete-reason")
    WebElement deleteReason;
    
	/*
	 * @FindBy(xpath= "(//button[@class=\"confirm right\"])[6]") WebElement
	 * confirmbtn;
	 */

    // ================= CONSTRUCTOR =================
    public PatientDetailsPage() {
        PageFactory.initElements(driver, this);
    }

    // ================= METHODS =================

    // 13. Verify attachment exists
    public boolean isAttachmentPresent() {
        return attachmentsList.size() > 0;
    }

    // 14. Verify recent visit has current date + "Attachment Upload" tag
    public boolean isRecentVisitWithAttachmentPresent() {
        String today = new SimpleDateFormat("dd.MMM.yyyy").format(new Date()); // Example: 14.Sep.2025

        for (int i = 0; i < recentVisitDates.size(); i++) {
            String date = recentVisitDates.get(i).getText().trim();
            String tag = recentVisitTags.get(i).getText().trim();
            if (date.equals(today) && tag.equalsIgnoreCase("Attachment Upload")) {
                return true;
            }
        }
        return false;
    }

    // 15. Click End Visit
    public void clickEndVisit() throws InterruptedException {
        action.fluentWait(driver, endVisitBtn, 15);
        action.JSClick(driver, endVisitBtn);
        action.fluentWait(driver, endVisitConfirm, 15);
        action.JSClick(driver,endVisitConfirm );
    }
    
    // 16. Delete patient
    public FindRecordPage deletePatient(String reason) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // Step 1: Click delete button (re-locate fresh each time)
            WebElement deleteBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("org.openmrs.module.coreapps.deletePatient"))
            );
            
            boolean clicked = false;
            int retries = 2;
            while (!clicked && retries > 0) {
                try {
                    System.out.println("Clicking Delete Patient button...");
                    deleteBtn.click();
                    clicked = true;
                } catch (StaleElementReferenceException e) {
                    System.out.println("⚠️ Delete button went stale, re-locating...");
                    deleteBtn = wait.until(
                        ExpectedConditions.elementToBeClickable(By.id("org.openmrs.module.coreapps.deletePatient"))
                    );
                    retries--;
                }
            }

            // Step 2: Wait for popup container
            WebElement modalContainer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("simplemodal-container"))
            );
            System.out.println("✅ Delete popup container appeared...");

            // Step 3: Reason input
            WebElement reasonInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("delete-reason"))
            );
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reasonInput);
            reasonInput.clear();
            reasonInput.sendKeys(reason);
            System.out.println("Entered reason: " + reason);

         // Step 4: Confirm button (scoped inside the modal)
            WebElement confirmBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[@id='simplemodal-container']//button[contains(@class,'confirm')]")
                )
            );

            // Scroll and force JS click
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", confirmBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmBtn);
            System.out.println("✅ Confirm clicked via JS");


        } catch (TimeoutException e) {
            System.out.println("❌ Popup elements not found in time. Debugging...");
            System.out.println(driver.getPageSource()); // Print DOM snapshot
            throw e;
        }

        return new FindRecordPage();
    }

}
