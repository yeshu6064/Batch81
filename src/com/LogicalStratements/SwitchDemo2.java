

// 2. First, ask the user to choose a category (1. Veg, 2. Non-Veg). Inside each case, 
// use a nested switch to let them pick one specific dish and print its final price.


package com.LogicalStratements;
import java.util.Scanner;
public class SwitchDemo2 {

	public static void main(String[] args) {
		System.out.println("Welcome to Tindham Restaurant");
		Scanner sc = new Scanner(System.in);

		double total_bill = 0;
		
		System.out.println("Enter Your Category");
		
		String catg = sc.next();
		
		switch(catg) {
		
		case "Veg" ->{
			String vyn = "";
			double VegTotalBill = 0;
			
			String items = sc.next();
			switch (items) {
			
			case "VB" -> {
				double vbprice = 500.00;
				System.out.println("Veg Biriyani : " + vbprice);
				VegTotalBill = VegTotalBill + vbprice;
			}
			
			case "MB" ->{
				double mbprice = 600.00;
				System.out.println("Mushroom Biriyani : " + mbprice);
				VegTotalBill = VegTotalBill + mbprice;
			}
			
			case "KB" ->{
				double kbprice = 620.00;
				System.out.println("Kaju Biriyani : " + kbprice);
				VegTotalBill = VegTotalBill + kbprice;
			}
			default -> System.out.println("Entered item is not available !!");
			
			}
			System.out.println("Do you want to continue with Veg Items? click Y for Yes N for No ..?");
			vyn = sc.next();
		}
		
		}

	}

}
