package parallelprocessing.sum;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;

public interface ForkJoinSum {
	
	public static void main(String[] args) {
		
		//1. Creamos el array con numeros aleatorios 
		      int[] nums = new int [10_000_000];
		      
		      Arrays.fill(nums, 2);
		      
		      ForkJoinPool pool = ForkJoinPool.commonPool();
		      
		      Long result = pool.invoke(new SumTask(nums, 0, nums.length));
		      
		      System.out.println("total sum of the array " + result);
	}

}
