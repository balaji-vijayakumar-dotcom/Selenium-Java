package week4.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LearnContextClick {
	public static void main(String[]args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.snapdeal.com/");
		
		WebElement mouseOver = driver.findElement(By.xpath("//span[text()='Home & Kitchen']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(mouseOver).perform(); 
	}

}
