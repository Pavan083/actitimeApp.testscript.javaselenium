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
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import actitimeApp.elementRepositary.TasksPage;
import actitimeApp.elementRepositary.TimetrackPage;
import actitimeApp.genericlib.Baseclass;
import actitimeApp.genericlib.CommonUtility;
import actitimeApp.genericlib.DataUtility;
@Listeners(actitimeApp.genericlib.ListenersImplementation.class)
public class CustomerCreation extends Baseclass {
		@Test(groups="smoke")
		public void Customercreation() throws EncryptedDocumentException, IOException
		{
		String customername=du.getDataFromExcelsheet("Sheet1", 0, 1);
		int num=cu.getRandomnum();
		customername=customername+num;
		TimetrackPage ttp=new TimetrackPage(driver);
		ttp.clickonTasks();
		TasksPage tp=new TasksPage(driver);
		System.out.println(tp.CustomercreationName(customername,du.getDataFromExcelsheet("Sheet1",1,1)));
		
//		driver.findElement(By.xpath("//a[@class='content tasks']")).click();
//		driver.findElement(By.xpath("//div[@class='addNewContainer']")).click();
//		driver.findElement(By.xpath("//div[contains(@class,'createNewCustomer')]")).click();
//		driver.findElement(By.xpath("//input[contains(@class,'newNameField')]")).sendKeys(customername);
//		driver.findElement(By.xpath("//textarea[contains(@placeholder,'Description')]")).sendKeys(du.getDataFromExcelsheet("Sheet1",1, 1));
//		driver.findElement(By.xpath("//div[text()='Create Customer']")).click();
//		cu.visibilityofelementExplicitlyWait(driver,By.xpath("//div[@class='titleEditButtonContainer']/div[2]"));
//		String customer=driver.findElement(By.xpath("//div[@class='titleEditButtonContainer']/div[1]")).getText();
//		System.out.println(customer);
		}
//		@Test
//		public void title()
//		{
//			System.out.println(driver.getTitle());
//		}
//		@Test
//		public void url()
//		{
//			System.out.println(driver.getCurrentUrl());
//		}
	}
