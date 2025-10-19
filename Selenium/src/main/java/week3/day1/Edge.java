package week3.day1;

public class Edge extends Safari{
	
	public void takeSnap() {
		
		System.out.println("takesnap by edge browser");
		
	}
	
	public void clearCookies() {
		
		System.out.println("clear cookies in edge browser");
		
	}
	
	public static void main(String[] args) {
		
		Edge eg = new Edge();
		
		eg.takeSnap();
		eg.clearCookies();
		eg.fullScreenmode();
		eg.readMoad();
		eg.openURL();
		eg.closeBrowser();
		eg.navigateBack();
		System.out.println(eg.browserName);
		System.out.println(eg.browserVersion);
		
	}

}
