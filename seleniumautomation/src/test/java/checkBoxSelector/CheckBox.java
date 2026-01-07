package checkBoxSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;

public class CheckBox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//for single checkbox
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		//for multiple checkbox
		List<WebElement> weekdays=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		//		for(int i=0;i<weekdays.size();i++)
		//		{
		//			weekdays.get(i).click();
		//		}
		//enhanced for loop
		//		for(WebElement weekday:weekdays)
		//		{
		//		weekday.click()	;
		//for selecting last 3checkboxes
		//		for(int i=4;i<weekdays.size();i++)
		//		{
		//			weekdays.get(i).click();
		//		}
		//		}
		//for selecting last checkboxes
		
		for(int i=0;i<3;i++)
		{
			weekdays.get(i).click();
		}
		Thread.sleep(2000);
		for(int i=0;i<weekdays.size();i++)
		{
			if(weekdays.get(i).isSelected())
			{
				weekdays.get(i)	.click();
			}
		}

	}
}
