

// 1.Write a Java program to calculate the sum of the first N natural numbers.

package com.LogicalStratements;

import java.util.Scanner;

public class SumOfNaturalNumbers {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		
		int n = sc.nextInt();
		
		int sum = 0;
		
		for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
		
		System.out.println("Natural Numbers Are :" + sum);

	}

}
