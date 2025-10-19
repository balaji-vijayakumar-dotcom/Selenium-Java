package week3.day2;

public class StringMethods {
	
	public static void main(String[] args) {
		
		String name = "TEST LEaf";
		
		String lowerCase = name.toLowerCase();
		String upperCase = name.toUpperCase();
		System.out.println("LowerCase"+ "  " +lowerCase);
		System.out.println("UpperCase"+ " "+upperCase);
		
		String value="no such element method";
		String[] split = value.split("e");
		for (int i=0; i < split.length; i++) {
			
			System.out.println(split[i]);
		}
		
		String data = "laxminarayana";
		String replace = data.replace('a','@');
		System.out.println(replace);
		
		String data1 = "All aRe 100S EquaL";
		String replaceAll = data1.replaceAll("[a-z]", "#");
		System.out.println("Replaceall"+" "+replaceAll);
		
		String val="balaji";
		String substring = val.substring(3);
		System.out.println("substing with:"+" "+substring);
		String substring2 = val.substring(1, 3);
		System.out.println("substing with:"+" "+substring2);
		
		String values ="1200";
		int int1 = Integer.parseInt(values);
		System.out.println("convert int :"+" "+int1);
		
		
	}

}
