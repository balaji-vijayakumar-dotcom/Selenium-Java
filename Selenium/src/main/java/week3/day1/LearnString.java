package week3.day1;

public class LearnString {
	
	public static void main(String[]args) {
		
		String name = "test leaf";
		String s = new String("test leaf");
		String b = new String("TEST leaf");
		
		int length = name.length();
		System.out.println("no of chars :"+length);
		
		if(name.equals(s)) {
			System.out.println("matched");
		}else {
			System.out.println("not matched");
		}
		
		if(s==b) {
			System.out.println("== matched");
		}else {
			System.out.println("== not matched");
		}
		
		if(name.equals(b)) {
			System.out.println(".equals() matched");
		}else {
			System.out.println(" .equals() not matched");
		}
		
		if(name.equalsIgnoreCase(b)) {
			System.out.println(" .equalsIgnorecase() matched");
		}else {
			System.out.println(" .equalsIgnoreCase() not matched");
		}
		
		String value = "selenium";
		boolean contains = value.contains("si");
		System.out.println("contains() -"+contains);
		
		char charAt = value.charAt(4);
		System.out.println("charAt (4) :"+charAt);
		
		char[] ch = value.toCharArray();
		for(int i=0; i<ch.length; i++) {
			System.out.println(ch[i]);
		}
		
		String data = "String";
		char[] charArray = data.toCharArray();
		for(int i = charArray.length-1; i >= 0; i--) {
			System.out.print(charArray[i]);
			
		}
		System.out.println(  );
		System.out.println(value.toUpperCase());
		System.out.println(value.toLowerCase());
		
	}
	
}
