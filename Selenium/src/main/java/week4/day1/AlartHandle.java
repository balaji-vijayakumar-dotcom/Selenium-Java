package week4.day1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import week3.day1.Chrome;

public class AlartHandle {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.leafground.com/alert.xhtml");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		WebElement prompt = driver.findElement(By.xpath("(//span[text()='Show'])[5]"));
		prompt.click();

		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Laxminarayana");
		Thread.sleep(2000);

		String text = alert.getText();
		System.out.println(text);
		Thread.sleep(2000);
		alert.accept();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String title = js.executeScript("return document.title;").toString();
		System.out.println(title);

		WebElement name = driver.findElement(By.id("confirm_result"));
		String text2 = name.getText();
		System.out.println(text2);

		if (name.equals(name)) {

			System.out.println("Verified");
		} else {

			System.out.println("not Verified");
		}
		
		if(name.equals(name)) {
			System.out.println("Verified Name");
		}else {
			System.out.println("Not Verrified Name");
		}
		
		driver.close();

	}

}
