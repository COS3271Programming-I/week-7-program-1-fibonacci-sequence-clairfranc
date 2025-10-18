package week7;

import java.util.Arrays;
import java.util.Scanner;

// Claire Francis, Week7Program1, October 17, 2025

// Your ULTIMATE COMPUTER  is going to use arrays to print part of the Fibonacci sequence, which  is 1,1,2,3,5,8,13,21,etc.
//  First ask the user how many Fibonacci numbers they would like to print (the user can choose a number between 1 and 32).  
// Then use an array to store the numbers requested.  Each subsequent term MUST BE COMPUTED BY THE PROGRAM as the sum of the previous terms.
// Then print those Fibonacci numbers. 

public class Week7Program1 {
	static Scanner userinput = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter how many Fibonacci numbers you would like to print (only choose a number between 1 and 32): ");
		int fibnum = userinput.nextInt();
		int result;
		
		int[] fib = new int[fibnum];
		
		fib[0] = 1;
		fib[1] = 1;

		System.out.println(fib[0]);
		System.out.println(fib[1]);
		

		
		for(int i = 2; i < fibnum; i++) {
			fib[i] = fib[i -1] + fib[i - 2];
			
			System.out.println(fib[i]);
			if(i % 5 == 0) {
				System.out.println();
	
				
			}
			
		

		}

		
		

	}

}
