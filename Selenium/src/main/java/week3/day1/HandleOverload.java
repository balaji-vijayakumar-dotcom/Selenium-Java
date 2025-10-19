package week3.day1;

public class HandleOverload {
	
public void firstMdl(String message,String status) {
		
		System.out.println(message+" "+status);
		
	}
	public void fitstMdl(String message,String status,Boolean isTakeaSnap) {
		
		System.out.println(message+" "+status+" "+isTakeaSnap);
		
	}

}
