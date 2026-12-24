

// 2. Store a hard coded string "Java123". Take a string input and print "Access Granted" if both strings match.

package com.LogicalStratements;

import java.util.Scanner;

public class Test02 {
	String b;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "java123";

		Scanner sc = new Scanner(System.in);
		
		String b = sc.next();
		
		if ( a.equals(b)) {
			System.out.println("Access Granted");
		}else {
			System.out.println("String Not Match");
		}
		
		

	}

}
