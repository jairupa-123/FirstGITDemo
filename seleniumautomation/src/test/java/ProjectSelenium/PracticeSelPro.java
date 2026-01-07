package ProjectSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.messages.types.Duration;
public class PracticeSelPro {

	public static ExcelReader excel=new ExcelReader(".//testdata.xlsx");

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
//		driver.manage().timeouts().implicitlywait(Duration.Ofseconds(20));
		driver.get("https://thinking-tester-contact-list.herokuapp.com/");	
		driver.manage().window().maximize();
		WebElement mailid=driver.findElement(By.xpath("//*[@id=\"email\"]"));
		mailid.sendKeys("swaroopanishitha469@gmail.com");
		WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Ammu@123");
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[normalize-space()='Add a New Contact'])[1]")).click();

 

		int rowcount=excel.getRowCount("Peopledata");
		System.out.println("Total no of rows:"+(rowcount-1));
		String Name=excel.getCellData("Peopledata","Name",2);
		System.out.println("Students name:"+Name);
		String Birth=excel.getCellData("Peopledata","Birthdate",2);
		System.out.println("Birth date:"+Birth);

	}
}
