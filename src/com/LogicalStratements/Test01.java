 
// 1. Take an integer input and print "Positive" if the number is greater than zero. if the number is less than zero print "negative".


// 3. Given an integer, print "Even" if it is divisible by 2 else print "odd"



package com.LogicalStratements;

import java.util.Scanner;

public class Test01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter your age :");
		
		int age = sc.nextInt();
		
		if(age > 0) {
			
			System.out.println("positive");
		}else {
			
			System.out.println("Negative");
		}
		

	}

}
