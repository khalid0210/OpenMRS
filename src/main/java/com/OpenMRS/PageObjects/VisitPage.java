package com.OpenMRS.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;
import com.fasterxml.jackson.databind.deser.Deserializers.Base;

public class VisitPage extends BaseClass {
	ActionDriver action = new ActionDriver();
	@FindBy (id="attachments.attachments.visitActions.default")
	WebElement attatchmentBtn;
	public  VisitPage() {
	    
	    PageFactory.initElements(driver, this);
	}
	
	 public AttachmentsPage clickOnAttachments() {
		 action.explicitWait(driver, attatchmentBtn, 10);
	        action.click(driver, attatchmentBtn);
	        return new AttachmentsPage(); // Navigate to Attachments page
	    }
}
