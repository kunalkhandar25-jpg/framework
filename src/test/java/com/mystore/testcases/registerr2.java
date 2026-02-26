package com.mystore.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.mystore.pgobject.Baseclass;
import com.mystore.pgobject.Register2;
import com.mystore.pgobject.indexpage;

public class registerr2 {
	
	public WebDriver driver ;
	@BeforeClass
	public void setup()
	{
		
		driver= new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void reisteruser() {
		indexpage ip =new indexpage(driver);
		Register2 r2=new Register2(driver) ;
			
		Baseclass bs=new Baseclass(driver);
	    Baseclass base = new Baseclass(driver);

		ip.click_on_register();
		ip.entername(base.ranname());
		ip.enteremail(base.genrateemail());
		ip.clickbtn();
		
		r2.enterdetail(bs.ranname(), bs.ranname(), bs.ranname(), bs.ranname(), bs.ranname(), bs.ranname());
		r2.enterdetail2(bs.ranname(), bs.ranname(), bs.rannum(), bs.rannum());
		r2.selectcoutry(4);
		r2.clickfbuton();
	}
	

}