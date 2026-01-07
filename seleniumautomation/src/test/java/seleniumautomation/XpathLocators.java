package seleniumautomation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class XpathLocators {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.nopcommerce.com/cart");
	driver.manage().window().maximize();
//	driver.findElement(By.xpath("//*[@id=\"small-searchterms\"]")).sendKeys("toys");
	driver.findElement(By.xpath("//a[text()='Build your own computer]"));
}
}
