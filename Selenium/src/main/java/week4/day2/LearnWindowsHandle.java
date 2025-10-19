package week4.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnWindowsHandle {
	public static void main(String[]args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://leafground.com/window.xhtml");
		driver.findElement(By.xpath("//span[text()='Open']")).click();
		
		String pwindow = driver.getWindowHandle();
		System.out.println(pwindow);
		String ptitle = driver.getTitle();
		System.out.println("Parent:-"+ptitle);
		
		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println("Get Windows Handle :-"+windowHandles);
		
		List<String> windowList = new ArrayList<String>(windowHandles);
		driver.switchTo().window(windowList.get(1));
		
		String ctitle = driver.getTitle();
		System.out.println("child:-"+ctitle);
		driver.findElement(By.id("email")).sendKeys("laxman@ece.com");
		
		driver.close();
		
		driver.switchTo().window(windowList.get(0));
		driver.findElement(By.xpath("//span[text()='Open Multiple']")).click();
		
		driver.quit();
		
	}

}
