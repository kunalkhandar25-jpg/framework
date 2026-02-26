package com.mystore.pgobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class indexpage extends Baseclass {
	
	public indexpage ( WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Signup / Login']")
	//@FindBy(xpath ="//a[normalize-space()='Signup / Login']")
	WebElement regisigbtn;
	
	@FindBy(xpath="//input[@placeholder='Name']")
	WebElement name;
	
	@FindBy(xpath="//input[@data-qa='signup-email']")
			WebElement siemail;
	
	@FindBy(xpath="//button[normalize-space()='Signup']")
	WebElement butn;
public void click_on_register() {
	regisigbtn.click();
}

public void entername(String named) {
	name.sendKeys(named);
}

public void enteremail(String emailed) {
	siemail.sendKeys(emailed);
}
    public void clickbtn() {
    	butn.click();
    }
    	
    }
