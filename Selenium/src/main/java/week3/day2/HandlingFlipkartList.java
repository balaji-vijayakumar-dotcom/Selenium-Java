package week3.day2;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFlipkartList {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		List<WebElement> List = driver.findElements(By.tagName("a"));
		int size = List.size();
		System.out.println("Total Number Of Lists :" + size);

		List<String> value = new ArrayList<String>();

		for (int i = 0; i < List.size(); i++) {

			value.add(List.get(i).getText());
		}
		Collections.sort(value);
		for (int i = 0; i < value.size(); i++) {

			System.out.println(value.get(i));
		}

//		System.out.println("--------------------------");
//		for(int i = 0; i < List.size(); i++) {
//			String text = List.get(i).getText();
//			System.out.println(text);
//		}

	}

}
