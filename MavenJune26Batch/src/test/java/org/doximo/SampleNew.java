package org.doximo;

import java.util.Date;

import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class SampleNew {
	public static WebDriver driver;
	
	
	@Test
	public void tc1() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/index.html");
		driver.findElement(By.id("login2")).click();
		
		Thread.sleep(2000);
		WebElement txtUser = driver.findElement(By.id("loginusername"));		
		txtUser.sendKeys("yoga123");		
		
		String user = txtUser.getAttribute("value");		
		System.out.println(user); 
		
		Assert.assertEquals("Verify the username","yoga123",user);		
		
		driver.findElement(By.id("loginpassword")).sendKeys("Yoga@123");
		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
		
		
		String title = driver.getTitle();
		boolean b = title.contains("STORE");
		
		Assert.assertTrue("Verify title",b);
		
		
	}

}
