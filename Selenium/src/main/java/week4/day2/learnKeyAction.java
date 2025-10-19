package week4.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class learnKeyAction {
	public static void main(String[]args) {
		
		ChromeDriver drive = new ChromeDriver();
		
		drive.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		drive.get("https://www.amazon.in/");
		
		drive.findElement(By.id("twotabsearchtextbox")).sendKeys("phone",Keys.ENTER);
	}

}
