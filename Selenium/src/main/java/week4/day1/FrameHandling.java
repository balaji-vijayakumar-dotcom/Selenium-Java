package week4.day1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement resultframe = driver.findElement(By.id("iframeResult"));
		driver.switchTo().frame(resultframe);

		driver.findElement(By.xpath("//button[text()='Try it']")).click();

		Alert alert = driver.switchTo().alert();

		alert.accept();
		WebElement returnmsg = driver.findElement(By.id("demo"));
		String text = returnmsg.getText();
		System.out.println(text);

		// driver.switchTo().defaultContent();
	}

}
