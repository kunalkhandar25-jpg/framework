package com.mystore.pgobject;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Baseclass {
	
	
	WebDriver driver;
	public Baseclass(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		
	


 public String genrateemail() {
     String prefix = RandomStringUtils.secure().nextAlphanumeric(6);
     return prefix + "@mail.com";
	 
 }
 public String rannum() {
     return RandomStringUtils.secure().nextNumeric(10);
	 
 }
 public String ranname() {
     return RandomStringUtils.secure().nextAlphabetic(6);
	 
 }
}
