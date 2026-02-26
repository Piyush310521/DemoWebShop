package com.component.register;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.*;


public class RegisterCompTest {
public static void main(String[] args) throws InterruptedException{
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	driver.findElement(By.className("ico-register")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("gender-female")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@id='gender-male']")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("FirstName")).sendKeys("Piyush");
	Thread.sleep(2000);
	driver.findElement(By.id("LastName")).sendKeys("Lingayat");
	Thread.sleep(2000);
	driver.findElement(By.id("Email")).sendKeys("piyushlingayat132001@gmail.com");
	Thread.sleep(2000);
	
	List<WebElement> passwordFields = driver.findElements(By.xpath("//input[@type='password']"));

	WebElement password = passwordFields.get(0);     
	WebElement confirmPassword = passwordFields.get(1); 

	
	password.sendKeys("MyPassword123");
	confirmPassword.sendKeys("MyPassword123");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@id='register-button']")).click();
		
	driver.close();
	
}
}
