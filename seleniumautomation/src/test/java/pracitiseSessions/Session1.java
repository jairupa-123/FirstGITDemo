package pracitiseSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Session1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.letskodeit.com/");
		driver.manage().window().maximize();

		String title=driver.getTitle();
		System.out.println(title);
		driver.findElement(By.xpath("//a[normalize-space()='ALL COURSES']")).click();


		WebElement allcourse=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[normalize-space()='Selenium WebDriver 4 With Java']")));
		allcourse.click();

		driver.findElement(By.xpath("//button[@class='dynamic-button btn btn-default btn-lg btn-enroll']")).click();
		driver.findElement(By.id("email")).sendKeys("swaroopanishitha469@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Bellamkonda");
		driver.findElement(By.id("last_name")).sendKeys("Swarupa");
		driver.findElement(By.id("//span[@class='paypal-button-text true']")).click();
	}

}
