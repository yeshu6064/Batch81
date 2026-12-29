

// Write a Java program to find all factors of a given number.

package com.LogicalStratements;

import java.util.Scanner;

public class FactorsOfGivenNumber {

	public static void main(String[] args) {
		System.out.println("Main Method Started ");
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		
		 for (int i = 1; i <= n; i++) {

	            if (n % i == 0) {
	                System.out.println("Factors Are : " + i);
	            }
	        }
		

	}

}
