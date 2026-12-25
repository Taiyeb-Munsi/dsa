package algorithms.utils;

import java.util.Random;

public class Utils {
	private Utils() {}

	public static int[] makeRandomArray(int size) {
		Random rand = new Random();
		int[] arr = new int[size];
		for (int i = 0; i < size; ++i) arr[i] = rand.nextInt(size);

		return arr;
	}

	public static boolean isSorted(int[] arr) {
		for (int i = 1; i < arr.length; ++i) {
			if (arr[i - 1] > arr[i]) return false;
		}

		return true;
	}
}
