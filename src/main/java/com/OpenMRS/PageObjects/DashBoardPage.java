package com.OpenMRS.PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class DashBoardPage extends BaseClass {
      RegistrationPage registor;
	 ActionDriver action = new ActionDriver();
	 
	    
	    
	    @FindBy(id="referenceapplication-registrationapp-registerPatient-homepageLink-referenceapplication-registrationapp-registerPatient-homepageLink-extension")
	    WebElement registerButton;
	    
	    public DashBoardPage() {
	        
	        PageFactory.initElements(driver, this);
	    }
	    
	    
	    
	    public RegistrationPage clickRegisterPatient() {
	    	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	          wait.until(ExpectedConditions.elementToBeClickable(registerButton));
	        action.click(registerButton);
	        return new  RegistrationPage();
	    }
}
