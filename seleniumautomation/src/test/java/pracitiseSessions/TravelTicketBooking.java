package pracitiseSessions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class TravelTicketBooking {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)");
		
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("SWARUPA ");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("BELLAMKONDA");
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("swaroopanishitha469@gmail.com");
		driver.findElement(By.xpath("//label[@for='gender-radio-2']")).click();
		driver.findElement(By.xpath("//input[@id='userNumber']")).sendKeys("9342223883");
		driver.findElement(By.xpath("//input[@id='dateOfBirthInput']")).click();
		Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@aria-label='Choose Friday, July 26th, 2024']")).click();
		driver.findElement(By.xpath("//*[@id=\"subjectsContainer\"]/div/div[1]")).sendKeys("ticket");
		driver.findElement(By.xpath("//label[@for='hobbies-checkbox-2']")).click();
		driver.findElement(By.xpath("//textarea[@id='currentAddress']")).sendKeys("chennai");

		WebElement state=driver.findElement(By.xpath("//div[@id='state']//div[contains(@class,'css-1wy0on6')]"));

		Select states=new Select(state);
		List<WebElement> op=states.getOptions();
		for(WebElement option:op)
		{
			if(option.getText().equals("Haryana"))
			{
				option.click();
				break;
			}

		}

		driver.findElement(By.xpath("//button[@id='submit']")).click();
	}

}
