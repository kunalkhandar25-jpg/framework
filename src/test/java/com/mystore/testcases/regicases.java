package com.mystore.testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.mystore.pgobject.Baseclass;
import com.mystore.pgobject.indexpage;

public class regicases {
	
	public WebDriver  driver;
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();

	}
	/*@AfterClass
	public void teardown() {
		driver.quit();
	}*/
	@Test
	public void verifyregistration() {
		
		indexpage ip =new indexpage(driver);
	    Baseclass base = new Baseclass(driver);


		ip.click_on_register();
		ip.entername(base.ranname());
		ip.enteremail(base.genrateemail());
		ip.clickbtn();


		
		
	}
	
	

}
