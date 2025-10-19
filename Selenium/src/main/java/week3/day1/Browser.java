package week3.day1;

public class Browser {

	String browserName = "default";
	String browserVersion = "V12.3.5";

	public void openURL() {

		System.out.println("open the browser");

	}

	public void closeBrowser() {

		System.out.println("close the browser");

	}

	public void navigateBack() {

		System.out.println("navigate back to previews browser page");

	}

	public static void main(String[] args) {
		Browser b = new Browser();

		b.openURL();
		b.closeBrowser();
		b.navigateBack();
		System.out.println(b.browserName);
		System.out.println(b.browserVersion);

	}

}
