package parallelprocessing.stream;

import java.util.Arrays;

public class StreamFiltering2 {
	public class StreamFiltering {
		public static void main(String[] args) {
			// 1. Creamos el array con numeros aleatorios
			int[] nums = new int[10_000_000];

			Arrays.fill(nums, 4);
			nums[0] = 3;
			nums[1] = 3;
			nums[10000] = 3;
			List<Integer> evenNums = new ArrayList<>();
			// filter data 
			int total = Arrays.stream(nums).parallel().
			         filter(num -> num % 2 == 0).sum();
			System.out.println(total);
		}
	}

	
}

