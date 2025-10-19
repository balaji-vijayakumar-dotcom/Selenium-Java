package week2.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumLogin {

	public static void main(String[] args) throws InterruptedException {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys("testleaf.2023@gmail.com");
		
		Thread.sleep(3000);
		driver.findElement(By.name("pass")).sendKeys("Tuna@321\r\n");
		
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		
		String title = driver.getTitle();
		System.out.println(title);
		
		Thread.sleep(3000);
		driver.close();


	}

}
