package WebdriverMethods;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class GetMethods {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com");
	Thread.sleep(5000);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
//	System.out.println( driver.getWindowHandle());
	driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
	Set<String> windowids= driver.getWindowHandles();
	System.out.println(windowids);
}

}
