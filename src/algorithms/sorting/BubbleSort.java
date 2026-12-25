package algorithms.sorting;

import algorithms.utils.Utils;

public class BubbleSort {
	public static void sort(int[] arr) {
		for (int i = 0; i < arr.length - 1; ++i) {
			boolean swap = false;
			for (int j = 0; j < arr.length - i - 1; ++j) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j + 1];
					arr[j + 1] = arr[j];
					arr[j] = temp;
					swap = true;
				}
			}

			if (!swap) return;
		}
	}

	public static void main(String[] args) {
		int[] arr = Utils.makeRandomArray(20);
		System.out.print("\n\nOriginal :");
		for (int i : arr) System.out.print(" " + i);
		System.out.println("");
		sort(arr);
		System.out.print("Sorted :");
		for (int i : arr) System.out.print(" " + i);
		System.out.println("\nIs Sorted : " + Utils.isSorted(arr));
	}
}
