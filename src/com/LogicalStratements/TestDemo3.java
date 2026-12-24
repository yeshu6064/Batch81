

// 1. Calculate the total electricity bill based on units consumed:
   //   • First 50 units: ₹0.50/unit
  // • Next 100 units (51–150): ₹0.75/unit
  // • Next 100 units (151–250): ₹1.20/unit
  //    • Above 250 units: ₹1.50/unit

package com.LogicalStratements;

import java.util.Scanner;

public class TestDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the units :");
		
		double bill;
		
		int units = sc.nextInt();
		
		if (units <= 50) {
			bill = units * 0.50;
		}
		else if (units >=51 && units <= 150) {
			bill = units * 0.75;
		}
		else if (units >=151 && units <= 250) {
			bill = units * 1.20 ;
		}
		else if (units > 250) {
			bill = units * 1.50;
		}
		
		else {
			System.out.println("Invalid !!");
			sc.close();
			return ;
		}

        System.out.println("Total Electricity Bill: Rs. " + bill);

        sc.close();
		

	}

}
