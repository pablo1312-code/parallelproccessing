package parallelprocessing.stream;

import java.util.Arrays;

public class StreamFiltering {
	public static void main(String[] args) {
		// 1. Creamos el array con numeros aleatorios
		int[] nums = new int[10_000_000];

		Arrays.fill(nums, 5);
		// filter data 
		int total = Arrays.stream(nums).parallel().
		         filter(num -> num % 2 == 0).sum();
		System.out.println(total);
	}
}
