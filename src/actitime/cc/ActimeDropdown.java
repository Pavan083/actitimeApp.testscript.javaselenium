package actitime.cc;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import actitimeApp.elementRepositary.GeneralsettingsPage;
import actitimeApp.elementRepositary.TimetrackPage;
import actitimeApp.genericlib.Baseclass;
import actitimeApp.genericlib.CommonUtility;
import actitimeApp.genericlib.DataUtility;

public class ActimeDropdown extends Baseclass {
	@Test(groups= {"smoke"})
	public void dropdown()
	{
		TimetrackPage tp=new TimetrackPage(driver);
		tp.clickongeneralsettingsOption();
		GeneralsettingsPage gsp=new GeneralsettingsPage(driver);
		List<WebElement> ugds=cu.getoptions(gsp.getUsergroupDropdown());
		for(WebElement ugd:ugds)
		{
			System.out.println(ugd.getText());
		}
//		driver.findElement(By.xpath("//div[@class='menuTable']/div[2]")).click();
//		driver.findElement(By.xpath("//ul[@id='popup_menu_items_content']/li[4]")).click();
//		WebElement usergroup=driver.findElement(By.id("userGroupNamingCodeSelect"));
//		List<WebElement> allopt=cu.getoptions(usergroup);
//		ArrayList al=new ArrayList();
//		for(WebElement optn:allopt)
//		{
//			al.add(optn.getText());
//		}
//		Collections.sort(al);
//		System.out.println(al);
//		Collections.reverse(al);
//		System.out.println(al);

	}
}


