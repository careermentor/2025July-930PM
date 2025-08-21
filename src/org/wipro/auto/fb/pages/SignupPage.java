package org.wipro.auto.fb.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.wipro.auto.fb.utilities.ReadConfigFile;

public class SignupPage 
{

	WebDriver driver;
	
	public SignupPage(WebDriver driver) 
	{
		this.driver=driver;
	}

	public void click_createnewaccount_bttn() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigFile.readelement("login_createnewaccount_xpath"))).click();
	}
	
	public void enter_first_name(String fname) throws Exception
	{
		driver.findElement(By.name(ReadConfigFile.readelement("signup_firstname_name"))).sendKeys(fname);
	}
	
	public void select_dob_day(String dob_day) throws Exception
	{
		
		Select dob_day1 = new Select(driver.findElement(By.name(ReadConfigFile.readelement("signup_dob_day_name"))));
		dob_day1.selectByVisibleText(dob_day);
		
		
	}
	
	public void click_gen_male_radiobttn() throws Exception
	{
		driver.findElement(By.xpath(ReadConfigFile.readelement("signup_gender_male_xpath"))).click();
	}
	
	public void enter_username_name(String uname) throws Exception
	{
		driver.findElement(By.name(ReadConfigFile.readelement("signup_username_name"))).sendKeys(uname);
	}
	
}
