package parallelprocessing.sum;

import java.util.Arrays;

/**
 * 
 */



public class ParallelStreamSum {
	public static void main(String[] args) {
			//1. Creamos el array con numeros aleatorios 
			      int[] nums = new int [10_000_000];
			      
			      Arrays.fill(nums, 3);
			      
			      Arrays.stream(nums).sum();
		
	}

}
