import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().window().maximize();
		//getwindowhandle()
		String windowid=driver.getWindowHandle();
		System.out.println("singlewindow:"+windowid);
		//getwindowhandles()
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> windowids=driver.getWindowHandles();
		List<String> windowidlist=new ArrayList(windowids);
//		String parentid=windowidlist.get(0);
//		String childid=windowidlist.get(1);
//		System.out.println("parentid:"+parentid);
//		System.out.println("childid:"+childid);
//		 
//		driver.switchTo().window(parentid);
//		System.out.println("parent title:"+driver.getTitle());
//		 
//		driver.switchTo().window(childid);
//		System.out.println("child title:"+driver.getTitle());
		for(String w:windowidlist)
		{
		 String ids=driver.switchTo().window(w).getTitle();
		 System.out.println(ids);
		}
	}

}
