package seleniumautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;

public class AutomationBrowse {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.opencart.com/");
		driver.manage().window().maximize();
	  driver.manage().deleteAllCookies();
		String acc_Title=driver.getTitle();
		if(acc_Title.equals("Your Store"))
		{
		System.out.println("testcase pass");	
		}
		else
		{
			System.out.println("tescase fail");
		}
	driver.close();
		
	}

}
