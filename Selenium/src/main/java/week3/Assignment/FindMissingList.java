package week3.Assignment;

import java.util.Arrays;

public class FindMissingList {

	public static void main(String[] args) {

		int[] numbers = { 1, 2, 3, 4, 10, 6, 8 };

		Arrays.sort(numbers);

		System.out.println("Missing number(s):");
		for (int i = 0; i < numbers.length - 1; i++) {
			if (numbers[i] + 1 != numbers[i + 1]) {

				int missingNumber = numbers[i] + 1;
				System.out.println(missingNumber);
			}
		}
	}
}
