package com.OpenMRS.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class ConfirmPage extends BaseClass{
	VisitPage visitPage;
	ActionDriver action = new ActionDriver();
@FindBy (xpath="//*[@id='org.openmrs.module.coreapps.createVisit']")
WebElement StartVisit;

@FindBy (id="start-visit-with-visittype-confirm")
WebElement confirmBtn;

public  ConfirmPage() {
    
    PageFactory.initElements(driver, this);
}

public void clickOnStartVisit() {
	action.explicitWait(driver, StartVisit, 10);
    action.click(driver, StartVisit);
}

public VisitPage clickOnConfirm() {
	action.explicitWait(driver, confirmBtn, 10);
    action.click(driver, confirmBtn);
    return new VisitPage();  
}
}
