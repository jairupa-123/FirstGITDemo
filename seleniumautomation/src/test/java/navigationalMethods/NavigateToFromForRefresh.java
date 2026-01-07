package navigationalMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;


public class NavigateToFromForRefresh {

	public static void main(String[] args) throws MalformedURLException {
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.orangehrm.com/en/orangehrm-starter-open-source-software/");
		//		URL myurl=new URL("https://www.orangehrm.com/en/orangehrm-starter-open-source-software/");//by using obj
		//		driver.navigate().to(myurl);
		driver.manage().window().maximize();
		driver.navigate().to("https://www.nopcommerce.com/en/demo");
		driver.navigate().to("https://www.nopcommerce.com/en/demo");
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		driver.navigate().refresh();
		
	}

	
	}


