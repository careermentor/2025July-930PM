package org.xyz.automation.fb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation
{
	
	WebDriver driver;
	
	@BeforeMethod
	public void launchBrowser()
	{
		
		driver= new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.close();
	}
	

	@Test
	public void login_func()
	{
		
		
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys("user1@gmail.com");
		
		driver.findElement(By.name("pass")).sendKeys("pass1234");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
	}
	
	@Test
	public void signup_func()
	{
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		
		driver.findElement(By.name("firstname")).clear();
		
		driver.findElement(By.name("firstname")).sendKeys("David");
		
		Select dob_day = new Select(driver.findElement(By.name("birthday_day")));
		dob_day.selectByVisibleText("10");
		
		driver.findElement(By.xpath("//label[text()='Male']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
		
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.name("websubmit"))));
		
		driver.findElement(By.name("websubmit")).click();
		
		//wait.pollingEvery(null)
		
	
		
	}
	
}
