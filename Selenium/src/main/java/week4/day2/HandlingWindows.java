package week4.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingWindows {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");

		ChromeDriver driver = new ChromeDriver(opt);

		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String title2 = driver.getTitle();
		System.out.println("Parent web Title : "+title2);

		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[text()=' FLIGHTS ']")).click();
		Set<String> flightwindow = driver.getWindowHandles();

		List<String> windowlist = new ArrayList<String>(flightwindow);
		driver.switchTo().window(windowlist.get(1));
		String title = driver.getTitle();
		System.out.println("Child web Title : " + title);

		Thread.sleep(5000);
		driver.switchTo().window(windowlist.get(0));
		driver.close();
		driver.quit();
	}

}
