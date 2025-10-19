package week8.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingExpection {
	
	public static void main (String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://leaftaps.com/opentaps/control/main");
		driver.findElement(By.id("username")).sendKeys("Demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		try {
		driver.findElement(By.className("decorativeubmit")).click();
		}catch(Exception e) {
			System.out.println(e);
			System.out.println("check locator");
		}
		finally {
			driver.close();
		}
		
	}

}
