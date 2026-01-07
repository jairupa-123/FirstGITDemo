package seleniumautomation;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class SearchBox {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		//		driver.findElement(By.name("search")).sendKeys("shoe");//using name
		
		boolean	logodisplayed =driver.findElement(By.id("logo")).isDisplayed();//using id
		
		List<WebElement> headerLink =driver.findElements(By.className("a"));//using classname
		System.out.println("total no of links:"+headerLink.size());
		
		List<WebElement> Link =driver.findElements(By.tagName("img"));//using tagname
		System.out.println("total no of images:"+Link.size());
		
	}

}


