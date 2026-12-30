


//  Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).

package com.LogicalStratements;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		
		int n = sc.nextInt();
		int sum = 0;
		
		
		for(int i = 1 ; i <= 10;i++) {
			
			System.out.println(n + "x" + i + "=" + (n * i));
		}
		sc.close();
		

	}

}
