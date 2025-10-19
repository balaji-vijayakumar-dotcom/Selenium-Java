  package week3.day1;

public class HandlingOverload extends HandleOverload{
	
	public void browser() {
		System.out.println("browser");
	}
	
	public void browser(int noOfbrowser , String browsername) {
		
		System.out.println(noOfbrowser+" "+browsername);
	}
	
	public int add(int a, int b) {
		return a+b;
	}
	
	public int add(int a, int b, int c) {
	
		return a+b+c;
	}
	
	public void firstModel(String message,String status) {
		
		System.out.println(message+" "+status);
		
	}
	public void firstModel(String message,String status,Boolean isTakeaSnap) {
		
		System.out.println(message+" "+status+" "+isTakeaSnap);
		
	}
	
	public static void main(String [] args) {
		
	HandlingOverload hold = new HandlingOverload();
	
	hold.browser();
	hold.browser(3, "chrome");
	int add = hold.add(2, 3);
	System.out.println(add);
	int add1 = hold.add(2, 3, 5);
	System.out.println(add1);
	
	
	hold.firstModel("First Statement","Available");
	
	hold.firstModel("Second Statement", "Busy", true);
	
	hold.firstMdl("altered", "Leave");
	
	hold.fitstMdl("notAltered", "meeting", false);
		
		
	}

}
