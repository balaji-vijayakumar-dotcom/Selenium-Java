package week3.day1;

public class Safari extends Browser{
	
	public void readMoad() {
		
		System.out.println("safari browser read mode");
		
	}
	
	public void fullScreenmode() {
		
		System.out.println("safari browser full screen mode");
	}
	
	public static void main(String[] args) {
		
		Safari sf = new Safari();
		
		sf.readMoad();
		sf.fullScreenmode();
		sf.openURL();
		sf.closeBrowser();
		sf.navigateBack();
		System.out.println(sf.browserName);
		System.out.println(sf.browserVersion);
	}

}
