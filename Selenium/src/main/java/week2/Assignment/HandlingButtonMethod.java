package week2.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingButtonMethod {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/button.xhtml");
		driver.manage().window().maximize();

		WebElement clickButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt90']"));
		clickButton.click();

		String title = driver.getTitle();
		if (title.equals("dashboard")) {
			System.out.println("Title is verified: " + title);
		} else {
			System.out.println("Title verification failed.");
		}
		driver.navigate().back();

		WebElement disabledButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt92']"));
		boolean isDisabled = !disabledButton.isEnabled();
		System.out.println("Is the button disabled? " + isDisabled);

		WebElement submitButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt94']"));
		int xCoordinate = submitButton.getLocation().getX();
		int yCoordinate = submitButton.getLocation().getY();
		System.out.println("Position of Submit button - X: " + xCoordinate + ", Y: " + yCoordinate);

		WebElement saveButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt96']"));
		String backgroundColor = saveButton.getCssValue("background-color");
		System.out.println("Background color of Save button: " + backgroundColor);
		
		WebElement sizeButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt98']"));
		int height = sizeButton.getSize().getHeight();
		int width = sizeButton.getSize().getWidth();
		System.out.println("Height: " + height + ", Width: " + width);

		//driver.close();
	}
}
