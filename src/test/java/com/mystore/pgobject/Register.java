package com.mystore.pgobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Register extends Baseclass {
	
	public Register(WebDriver driver) {
		
		super(driver);
	}
		
		@FindBy(xpath="//input[@placeholder='Name']")
		WebElement firstname;
		
		@FindBy(name="email")
		WebElement email;
		@FindBy(xpath="//input[@placeholder='Name']")
		WebElement password;
		@FindBy(id="password-confirmation")
		WebElement passwordconfirmation;
		@FindBy(xpath="//input[@placeholder='Name']")
		WebElement creatbtn;
		
		
		public void enterdetai1(String fname, String lname,String emmail) {
			firstname.sendKeys(fname);
			email.sendKeys(emmail);
			
		}
		public void enterdetails2(String passowrd,String conpasssword) {
			
			creatbtn.click();
			
			
		}
		

	
	
	

}
