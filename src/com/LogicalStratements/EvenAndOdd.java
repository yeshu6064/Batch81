

// Write a Java program to print even and odd numbers separately from 1 to N.   

package com.LogicalStratements;

import java.util.Scanner;

public class EvenAndOdd {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		
		
		for(int i = 1 ; i <= n ; i++) {
			 if(i % 2 == 0) {
				 System.out.println("even numbers :" +i);
			 }
		}
		
		for (int i = 1 ; i <= n ; i++) {
			if(i%2!=0) {
				System.out.println("Odd Number :" + i);
			}
			
		}

	}

}
