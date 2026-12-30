



// Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).
package com.LogicalStratements;

import java.util.Scanner;

public class FactorialOfNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number");
		
		int n = sc.nextInt();
		
		int fact = 1;
		
		for(int i = 1; i <= n ; i++) {
			fact = fact * i ;
		}
		System.out.println("Factorial of " + n + " is: " + fact);

        sc.close();
		

	}

}
