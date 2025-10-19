package week3.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LearnListMethods {
	
	public static void main(String[]args) {
		
		List<String> days = new ArrayList<String>();
		days.add("Sunday");
		days.add("Monday");
		days.add("Tuesday");
		days.add("Wednesday");
		days.add("Thirsday");
		days.add("Friday");
		days.add("Saturday");
		
		System.out.println("Add the Mentors Name :"+days);
		
		System.out.println(  );
		days.add(2, "mon");
		System.out.println(days);
		
		System.out.println(  );
		String string = days.get(5);
		System.out.println("get():"+string);
		
		System.out.println(  );
		days.add("Weekdays");
		System.out.println(days);
		
		System.out.println(  );
		days.remove(1);
		System.out.println(days);
		
		System.out.println(  );
		Collections.sort(days);
		
		for(int i=0; i<days.size(); i++) {
			System.out.println(days.get(i));
		}
		 
		days.clear();
		System.out.println(days);
		
	}

}
