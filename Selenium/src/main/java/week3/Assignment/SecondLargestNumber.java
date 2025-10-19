package week3.Assignment;

import java.util.Arrays;

public class SecondLargestNumber {

	public static void main(String[] args) {

		int[] array = { 3, 2, 11, 4, 6, 7 };

		Arrays.sort(array);

		if (array.length >= 2) {
			int secondLargest = array[array.length - 2];
			System.out.println("Second largest number: " + secondLargest);
		} else {
			System.out.println("Array length is less than 2, cannot find the second largest number.");
		}
	}
}