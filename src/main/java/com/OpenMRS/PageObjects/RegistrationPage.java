package com.OpenMRS.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class RegistrationPage extends BaseClass{

	ConfirmPage confirm;
	 ActionDriver action = new ActionDriver();
	 
	 @FindBy(name="givenName")
	    WebElement given;
	 
	 @FindBy(name="middleName")
	    WebElement middle;
	 
	 @FindBy(name="familyName")
	    WebElement familyName;
	 
	 @FindBy(id="next-button")
	    WebElement nextButton;
	 
	 @FindBy(name="gender")
	    WebElement male;
	 
	 @FindBy(id="birthdateDay-field")
	    WebElement date;
	 
	 @FindBy(id="birthdateMonth-field")
	    WebElement month;
	 
	 @FindBy(id="birthdateYear-field")
	    WebElement year;
	 
	 @FindBy(id="address1")
	    WebElement address1;
	 
	 @FindBy(id="cityVillage")
	    WebElement cityVillage;
	 
	 @FindBy(id="stateProvince")
	    WebElement stateProvince;
	 
	 @FindBy(id="country")
	    WebElement country;
	 
	 @FindBy(id="postalCode")
	    WebElement postalCode;
	 
	 @FindBy(name="phoneNumber")
	    WebElement phoneNumber;
	 
	 @FindBy(id="relationship_type")
	    WebElement relationship_type;
	 
	 @FindBy(xpath="//input[@placeholder='Person Name']")
	    WebElement Person_Name;
	 
	 @FindBy(id="submit")
	    WebElement submit;
	 
	 public RegistrationPage () {
	        
	        PageFactory.initElements(driver, this);
	    }
	 
	 public void enterDemographics(String fName, String mName, String lName, String gender,
             String day, String mon, String yr) throws InterruptedException {
		 action.fluentWait(driver, given, 10);
		 action.type(given, fName);
		 action.fluentWait(driver, middle, 10);
	        action.type(middle, mName);
	        action.fluentWait(driver, familyName, 10);
	        action.type(familyName, lName);
	        action.click(nextButton);
	        action.fluentWait(driver, male, 15);
	        Thread.sleep(3000);
	        Select select = new Select(male);
	        select.selectByVisibleText(gender);
	        action.click(nextButton);
	        
	        action.fluentWait(driver, date, 15);
	        action.type(date, day);
	        action.fluentWait(driver, month, 15);
	        Select select1 = new Select(month);
	        select1.selectByVisibleText(mon);
	        action.fluentWait(driver, year, 15);
	        action.type(year, yr);
	        action.fluentWait(driver, nextButton, 15);
	        action.click(nextButton);
	        
	        
	 }
	 public void enterContactInfo(String addr, String city, String state, String ctry, String pCode, String phone) {
	        action.type(address1, addr);
	        action.type(cityVillage, city);
	        action.type(stateProvince, state);
	        action.type(country, ctry);
	        action.type(postalCode, pCode);
	        action.click(nextButton);
	        action.type(phoneNumber, phone);

	        action.click(nextButton);
	    }
	 
	 public void enterRelationship(String relationType, String person) {
		 Select select2 = new Select(relationship_type);
	        select2.selectByVisibleText(relationType);
	       
	        action.type(Person_Name, person);

	        action.click(nextButton);
	    }
	 public ConfirmPage clickSubmit() {
	        action.click(submit);
	        return new ConfirmPage();
	    }
	    
}
