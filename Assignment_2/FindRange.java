
/*
 * File: FindRange.java
 * Name: 
 * Section Leader: 
 * --------------------
 * This file is the starter file for the FindRange problem.
 */

import acm.program.*;

public class FindRange extends ConsoleProgram {
	public void run() {
		println("This program finds the range of your data");
		int k = readInt();
		int highest = k;
		int lowest = k;
		int n = 1;
		/*
		 * in this case program ends before it begins which defeats the purpose
		 * of finding the range for data
		 */
		if (k == 0) {
			println("Please enter a proper value!");
		} else {
			/*
			 * this while loop keeps track of the highest and lowest numbers
			 * entered, when the user inputs a number if it's more than the
			 * previous highest value then it's value is set to new one and same
			 * goes to the lowest value
			 */
			while (n != 0) {
				n = readInt();
				if (n > highest) {
					highest = n;
				}
				if (n < lowest && n != 0) {
					lowest = n;
				}
			}
			println("Highest number entered is " + highest);
			println("Lowest number entered is " + lowest);
		}
	}
}
