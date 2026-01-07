package dropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2#google_vignette");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		driver.findElement(By.xpath("//input[@value='Java']")).click();//for single dropdown option
		List<WebElement>options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));//for all the options
		System.out.println("no of option:"+options.size());
		//		for(WebElement boot:options)
		//		{
		//			System.out.println(boot.getText());
		//		}
		//for multiple options
		for(WebElement boot:options)
		{
			String bootstrap=boot.getText();
			if(bootstrap.equals("java") || bootstrap.equals("MySql") || bootstrap.equals("python"))
					{
				boot.click();
					}
		}
	}


}

