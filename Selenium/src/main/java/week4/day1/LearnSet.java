package week4.day1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class LearnSet {

	public static void main(String[] args) {

		int[] number = { 22, 12, 4, 16, 8, 10, 2, 14, 6, 18, 20, 4, 6 };

		Set<Integer> unq = new HashSet<Integer>();
		Set<Integer> unque = new TreeSet<Integer>();
		Set<Integer> dup = new TreeSet<Integer>();
		Set<Integer> unqu = new LinkedHashSet<Integer>();

//		for (int i = 0; i < number.length; i++) {
//
//			unque.add(number[i]);
//			unqu.add(number[i]);
//			unq.add(i);
//		}
//		System.out.println(unq);
//		System.out.println(unqu);
//		System.out.println(unque);

		for (Integer i : number) {
			if (!unq.add(i)) {
				dup.add(i);
			}
	//		unq.add(i);
			unqu.add(i);
			unque.add(i);
		}
		System.out.println(dup);
		System.out.println(unq);
		System.out.println(unqu);
		System.out.println(unque);
		
		List<Integer> data = new ArrayList<Integer>(unq);
		
		Integer integer = data.get(5);
		System.out.println(integer);
	}

}
