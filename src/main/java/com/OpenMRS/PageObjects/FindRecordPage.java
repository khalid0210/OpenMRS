package com.OpenMRS.PageObjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class FindRecordPage extends BaseClass {

    ActionDriver action = new ActionDriver();

    @FindBy(id = "patient-search")
    WebElement searchBox;

    @FindBy(xpath = "//table[@id='patient-search-results-table']//tr")
    List<WebElement> patientRows;

    public FindRecordPage() {
        PageFactory.initElements(driver, this);
    }

    
    public boolean isPatientDeleted(String patientNameOrId) {
        // Enter search text
        action.type(searchBox, patientNameOrId);

        // Wait a little for results to refresh (optional explicit wait recommended)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Check if any row contains the patientNameOrId
        for (WebElement row : patientRows) {
            if (row.getText().contains(patientNameOrId)) {
                return false; // patient still exists
            }
        }
        return true; // patient not found → deleted
    }
}
