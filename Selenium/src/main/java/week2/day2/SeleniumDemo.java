package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDemo {

	public static void main(String[] args) throws InterruptedException {
		
		 ChromeDriver driver = new ChromeDriver();
			
			driver.get("http://leaftaps.com/opentaps/control/main");
			
			driver.manage().window().maximize();
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='USERNAME']")).sendKeys("demosalesmanager");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='PASSWORD']")).sendKeys("crmsfa");
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@value='Login']")).click();
			
			
			
			driver.findElement(By.xpath("//input[@value='Logout']")).click();
			
			

	}

}
