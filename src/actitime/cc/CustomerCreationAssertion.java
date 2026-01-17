package actitime.cc;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import actitimeApp.genericlib.Baseclass;
import actitimeApp.genericlib.CommonUtility;
import actitimeApp.genericlib.DataUtility;


public class CustomerCreationAssertion extends Baseclass {
		@Test
		public void Customercreation() throws EncryptedDocumentException, IOException
		{
		String customername=du.getDataFromExcelsheet("Sheet1", 0, 1);
		int num=cu.getRandomnum();
		customername=customername+num;
		driver.findElement(By.xpath("//a[@class='content tasks']")).click();
		driver.findElement(By.xpath("//div[@class='addNewContainer']")).click();
		driver.findElement(By.xpath("//div[contains(@class,'createNewCustomer')]")).click();
		driver.findElement(By.xpath("//input[contains(@class,'newNameField')]")).sendKeys(customername);
		driver.findElement(By.xpath("//textarea[contains(@placeholder,'Description')]")).sendKeys(du.getDataFromExcelsheet("Sheet1",1, 1));
		driver.findElement(By.xpath("//div[text()='Create Customer']")).click();
		cu.visibilityofelementExplicitlyWait(driver,By.xpath("//div[@class='titleEditButtonContainer']/div[2]"));
		String customer=driver.findElement(By.xpath("//div[@class='titleEditButtonContainer']/div[1]")).getText();
	    Assert.assertEquals(customername, customer);
	    System.out.println("pass");
		
		
		}
		@Test
		public void title()
		{
			System.out.println(driver.getTitle());
		}
		@Test
		public void url()
		{
			System.out.println(driver.getCurrentUrl());
		}
	}

