package dropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement countrydwn=driver.findElement(By.xpath("//select[@id='country']"));
		Select countryele=new Select(countrydwn);
		//countryele.selectByIndex(1);//by using index
//		countryele.selectByValue("japan");//by using value
//		countryele.selectByVisibleText("Brazil");//by using visibletext
		
		//to capture all the options from dropdown
		List<WebElement>options=countryele.getOptions();
		System.out.println("no of names:"+options.size());
		
		//to enter all the options
//		for(int i=0;i<options.size();i++)
//		{
//			System.out.println( options.get(i).getText());
//		}
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
	}

}
