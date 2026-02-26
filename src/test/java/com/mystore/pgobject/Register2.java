package com.mystore.pgobject;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class Register2 extends Baseclass{
	
	public Register2(WebDriver driver) {
		
		super(driver);
			}
	
	
	@FindBy(id="id_gender1")
	WebElement rbtn;
	
	@FindBy(id="name")
	WebElement name;
	@FindBy(id="email")
	WebElement email;

	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="first_name")
	WebElement fname;
	
	@FindBy(id="last_name")
	WebElement lname;
	
	@FindBy(id="company")
	WebElement cmpy;
	
	@FindBy(id="address1")
	WebElement address1;
	
	@FindBy(id="city")
	WebElement city;
	
	@FindBy(id="zipcode")
	WebElement zipcode;
	
	@FindBy(id="mobile_number")
	WebElement mobile_number;
	@FindBy(id="country")
	WebElement countrys;
	////India
	@FindBy(xpath="//button[normalize-space()='Create Account']")
	WebElement fbutton;
	@FindBy(id="state")
	WebElement state;
	
	public void enterdetail(String nme ,String Statr,String pswrd , String fnme, String lnme, String cmpny ) {
		rbtn.click();
		name.sendKeys(nme);
	//	email.sendKeys(eml);  gpt disable
		password.sendKeys(pswrd);
		fname.sendKeys(fnme);
		lname.sendKeys(lnme);
		cmpy.sendKeys(cmpny);
		state.sendKeys(Statr);
		
		
		
	}
	public void enterdetail2(String addr ,String cty, String zpcd , String mnumb ) {
		address1.sendKeys(addr);
		city.sendKeys(cty);
		mobile_number.sendKeys(mnumb);
		zipcode.sendKeys(zpcd);
	}
	
	public void selectcoutry(int num ) {
	 {

		    Select sel = new Select(countrys);
		    List<WebElement> options = sel.getOptions();

		    Random rand = new Random();
		    int randomIndex = rand.nextInt(options.size() - 1) + 1;

		    sel.selectByIndex(randomIndex);
		}
	}
      public void  clickfbuton(){
    	  fbutton.click();
	 
 }
	
	
	

}
