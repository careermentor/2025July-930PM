package org.xyz.automation.fb;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class AdvancedSelenium
{
	
	WebDriver driver;
	
	@Test
	public void handleFrames() throws Exception
	{
		
		driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/frames");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		CaptureScreenshot.testresults(driver,"handleFrames");
	}
	
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception
	{
		
		driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.findElement(By.className("signin-btn")).click();
		
		Thread.sleep(5000);
		
		driver.switchTo().alert().accept();
		
		CaptureScreenshot.testresults(driver,"handleAlerts");
		
	}
	
	@Test(enabled=false)
	public void handleMouse()
	{
		
		driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.mphasis.com/home.html");
		
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[contains(text(),'HealthCare')]"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[contains(text(),'HealthCare')]"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windid = driver.getWindowHandles();
		
		System.out.println(windid);
		
		Iterator<String> itr = windid.iterator();
		
		String win1 = itr.next();
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
		
		
		
		//WebElement src = driver.findElement(By.id("src1"));
		//WebElement tgt = driver.findElement(By.id("tgt1"));
		
		//act.dragAndDrop(src, tgt);
		
		
	}
	
	
	@Test(enabled=false)
	public void handleKB()
	{
		
		driver= new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		act.sendKeys("user1").perform();
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		//act.sendKeys(Keys.TAB).perform();
		
		//act.sendKeys("pass12345").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
	
	}
	
	
}
