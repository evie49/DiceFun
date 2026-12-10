/*Timbit Challenge
 * Evelyn Yeung
 * 2027
*/
package newpackage;

import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
		
		// obtain user input
		System.out.println("Name: ");
		Scanner kbd = new Scanner(System.in);
		String name = kbd.nextLine();
		System.out.println("How many Timbits? ");
		int numBits = kbd.nextInt();
		
		double pricePerTimbit = 0.25;
		double pricePerGroup = 1.10;
		
		// check for valid input
		if (numBits <= 0) {
			System.out.println("Invalid number. Try again.");
		}
		else {
			double totalCost = 0.0;
			int groupSize = 5;
			int numGroups = numBits/groupSize; 
			int extraBits = numBits%groupSize;
			
			totalCost = numGroups/5 * pricePerGroup + (numBits/5) * pricePerTimbit;
			
			System.out.printf("Total Cost is $%.02f\n", + totalCost);
		}
		
	}

}
