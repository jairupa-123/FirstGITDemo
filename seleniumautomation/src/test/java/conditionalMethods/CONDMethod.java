package conditionalMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CONDMethod {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register");
//		WebElement search=driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[2]/div[1]/a/img"));
//		System.out.println(search.isDisplayed());
//		boolean status=driver.findElement(By.xpath("//input[@id='small-searchterms']")).isDisplayed();
//		System.out.println("is enebled?:"+status);
	WebElement gender=driver.findElement(By.xpath("//input[@id='gender-male']"));
		System.out.println(gender.isSelected());
//	System.out.println("is gender selected before?:"+gender);
		gender.click();
//		System.out.println("is gender selected after?:"+gender);
		System.out.println(gender.isSelected());
	}

}
