package com.OpenMRS.PageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class LoginPage extends BaseClass  {
	DashBoardPage dashBoard;
    ActionDriver action = new ActionDriver();
    
    @FindBy(id="username")
    WebElement username;
    
    @FindBy(id="password")
    WebElement password;
    
    @FindBy(xpath="//li[text()='Laboratory']")
    WebElement laboratory;
    
    @FindBy(id="loginButton")
    WebElement loginButton;
    
    public LoginPage() {
		PageFactory.initElements(driver, this);
	}
    
    
    public void login(String user, String pass) {
    	action.type(username, user);  
        action.type(password, pass);  
        action.click(laboratory);
        
    }
   public DashBoardPage clickOnLogin() {
	   action.click(loginButton);
       return new DashBoardPage();
   }
   
   public String getDashBoardTitle() {
		String openMRSTitle=driver.getTitle();
		return openMRSTitle;
	}
}
