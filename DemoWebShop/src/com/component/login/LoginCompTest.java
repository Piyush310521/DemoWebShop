package com.component.login;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;

import java.nio.channels.Selector;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.*;


public class LoginCompTest {
public static void main(String[] args) throws InterruptedException{
	

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys("piyushlingayat132001@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("MyPassword123");
	driver.findElement(By.xpath("//input[@value='Log in']")).click();

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4000));
	
//	List<WebElement> list = driver.findElements(By.className("list"));
//	for(WebElement web : list) {
//		
//		web.click();
//		Thread.sleep(2000);// found out some element(Category) not being clickable
//		//only the one with active state are being clicked that is Apparal and shoes.
//	}
	
	for(int i = 0;i<5;i++) {
		driver.findElement(By.linkText("Books")).click();
		WebElement web1 = driver.findElement(By.id("products-orderby"));
		Select sel = new Select(web1);
		sel.selectByIndex(i);
		Thread.sleep(2000);
		driver.navigate().back();
		
	}	
}
}
