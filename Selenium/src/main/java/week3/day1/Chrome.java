package week3.day1;

public class Chrome extends Edge{
	
	public void openIncognito() {
		
		System.out.println("chrome browser incognito mode");
		
	}
	
	public void  clearCache() {
		
		System.out.println("clear cache in chrome browser");
		
	}
	
	public static void main(String[] args) {
		
		Chrome ch = new Chrome();
		
		ch.openIncognito();
		ch.clearCache();
		ch.clearCookies();
		ch.takeSnap();
		ch.fullScreenmode();
		ch.readMoad();
		ch.openURL();
		ch.closeBrowser();
		ch.navigateBack();
		System.out.println(ch.browserName);
		System.out.println(ch.browserVersion);
	}

}
