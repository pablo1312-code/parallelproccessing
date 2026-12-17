package parallelprocessing.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFiltering2 {
	public static void main(String[] args) {
		// Creamos el array
		int[] nums = new int[10_000_000];

		Arrays.fill(nums, 4);
		nums[0] = 3;
		nums[1] = 3;
		nums[10000] = 3;

		// Filtramos en paralelo y dejamos que el stream cree la lista
		List<Integer> evenNums = Arrays.stream(nums).parallel().filter(num -> num % 2 == 0).boxed() // int -> Integer
				.collect(Collectors.toList());

		System.out.println(evenNums.size());
	}
}

