package actitime.cc;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import actitimeApp.genericlib.Baseclass;
import actitimeApp.genericlib.CommonUtility;
import actitimeApp.genericlib.DataUtility;

public class ActitimeAlertpopup extends Baseclass{
	@Test(groups="system")
	public void Alertpopup() throws EncryptedDocumentException, IOException
		{
		String customername=du.getDataFromExcelsheet("Sheet1", 0, 1);
		driver.findElement(By.xpath("//div[@class='menuTable']/div[2]/div[1]")).click();
		driver.findElement(By.xpath("//a[text()='Types of Work']")).click();
		driver.findElement(By.xpath("//span[text()='Create Type of Work']")).click();
		driver.findElement(By.name("name")).sendKeys(customername);
		driver.findElement(By.xpath("//td[@id='ButtonPane']/input[2]")).click();
		String msg=cu.getMsgfromAlert(driver);
		System.out.println(msg);
		cu.alertCancel(driver);
		}
}
