import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotAs {

	public static void main(String[] args) throws InterruptedException, IOException {
			WebDriver driver=new ChromeDriver();
			
			driver.get("https://tutorialsninja.com/demo/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			File src=driver.findElement(By.id("search")).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src,new File(System.getProperty("user.dir")+"//Screenshot.png"));
			driver.quit();
	}

} 

