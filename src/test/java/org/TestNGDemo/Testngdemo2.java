package org.TestNGDemo;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Testngdemo2 {
	public static WebDriver driver;
	@Parameters({"id","ps"})
	@Test
	public void nm1(String id,String ps){
		
		driver.findElement(By.xpath("(//input[contains(@class,'input_error for')])[1]")).sendKeys(id);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys(ps);
		driver.findElement(By.xpath("//input[contains(@class,'submit-button bt')]")).click();
		String txt = driver.findElement(By.xpath("//span[@class='title']")).getText();
		Assert.assertEquals("Products",txt);
		System.out.println("nm1");
		
	}
	@Test
	public void nm2(){
		
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']")).click();
		String txt1 = driver.findElement(By.xpath("(//div[@class='inventory_item_name '])[1]")).getText();
		Assert.assertEquals("Sauce Labs Backpack",txt1);
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
		System.out.println("nm2");

	}
	@Test
	public void nm3(){

		driver.findElement(By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']")).click();
		driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Nitish");
		driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("kannan");
		driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("456678");
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn_action btn_medium cart_button']")).click();
		System.out.println("nm3");

		
	}
	@BeforeClass
	public void beforeclass() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	@AfterClass
	public void Afterclass() {
		 driver.quit();
	}
	@BeforeMethod
	public void beforeMethod() {
		Date d=new Date();
		System.out.println("stat time"+d);
	}
	@AfterMethod
	public void afterMethod() {
		Date d=new Date();
		System.out.println("end time"+d);
	}	

}
