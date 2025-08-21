package org.xyz.automation.fb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchData
{
	
	WebDriver driver;
	
	@Test
	public void launchBrowser() throws Exception
	{
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		String exp_URL = "https://www.facebook.com/";
		
		driver.get(exp_URL);
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		String act_URL = driver.getCurrentUrl();
		
		Assert.assertEquals(act_URL, exp_URL);
		
		String exp_title = "Facebook – log in or sign up";
		
		String act_title = driver.getTitle();
		
		Assert.assertEquals(act_title, exp_title);
		
		String exp_username = "Email address or phone number";
		
		String placeholder =  driver.findElement(By.id("email")).getDomAttribute("placeholder");
		
		Assert.assertEquals(placeholder, exp_username);
		
		String exp_loginPage = "Log in";
		
		String act_loginBttn = driver.findElement(By.cssSelector("[data-testid='royal-login-button']")).getText();
		
		Assert.assertEquals(act_loginBttn, exp_loginPage);
		
		System.out.println(driver.findElement(By.cssSelector("[data-testid='royal-login-button']")).getLocation());
		
		//System.out.println(driver.getPageSource());
		
		System.out.println(driver.findElement(By.cssSelector("[data-testid='royal-login-button']")).isEnabled());
		
		System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Facebook helps')]")).isDisplayed());
		
		//driver.findElement(By.cssSelector("[data-testid='royal-login-button']")).isSelected();
		
		
		driver.quit(); //will close all the window
		
	
	}
	
}
