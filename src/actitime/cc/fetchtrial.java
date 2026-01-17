package actitime.cc;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class fetchtrial {
	public  List<String> fetch() {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver= new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.actitime.com/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.id("keepLoggedInCheckBox")).click();
		driver.findElement(By.id("loginButton")).click();
		driver.findElement(By.xpath("//div[@class='menuTable']//div[@class='topMenuButton preventPanelsHiding']//div[contains(@class,'menu_button_setting')]")).click();
		driver.findElement(By.xpath("//ul[@id='popup_menu_items_content']/li[4]")).click();
		WebElement currency=driver.findElement(By.id("currencySignFieldPredefined"));
		Select s=new Select(currency);
		List <WebElement> allcurency=s.getOptions();
		List<String> cur = null;
		for(WebElement cu:allcurency)
		{
			cur.add(cu.getText());
		}
		return cur;
	}
	public static void main(String[] args) {
	fetchtrial ft=new fetchtrial();
	ft.fetch();
	}
}
