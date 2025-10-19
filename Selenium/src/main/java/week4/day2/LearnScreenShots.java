package week4.day2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnScreenShots {
	public static void main(String[]args) throws IOException {
		
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://jqueryui.com/droppable/");
		WebElement d = driver.findElement(By.xpath("//h1[text()='Droppable']"));
		
		File scr = d.getScreenshotAs(OutputType.FILE);
		File desh = new File("./screenshort/img1.Png");
		FileUtils.copyFile(scr, desh);
		
	}
}
