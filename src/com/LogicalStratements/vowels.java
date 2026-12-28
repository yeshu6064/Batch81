


// 1. Take a single alphabet character and check whether it is a vowel (a, e, i, o, u in both cases) or a consonant.

package com.LogicalStratements;

import java.util.Scanner;

public class vowels {

	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a character:");
	        char ch = sc.next().charAt(0);

	        switch (ch) {

	            case 'a':
	            case 'e':
	            case 'i':
	            case 'o':
	            case 'u':
	            case 'A':
	            case 'E':
	            case 'I':
	            case 'O':
	            case 'U':
	                System.out.println(ch + " is a Vowel");
	                break;

	            default:
	                System.out.println(ch + " is a Consonant");
	        }

	        sc.close();
	    }
	}



