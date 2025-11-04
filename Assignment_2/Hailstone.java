
/*
 * File: Hailstone.java
 * Name: 
 * Section Leader: 
 * --------------------
 * This file is the starter file for the Hailstone problem.
 */

import acm.program.*;

public class Hailstone extends ConsoleProgram {
	public void run() {
		int n = readInt("Enter a natural number: ");
		int m = 0;
		// since Hailstone sequence is only defined for positive integers this
		// message is necessary
		if (n < 1) {
			println("Hailstone sequence is not defined for your number");
		} else {
			/*
			 * this while loop generates each component of the Hailstone
			 * sequence and doesn't stop until inputed value "n" equals 1 from
			 * various divisions and multiplications
			 */
			while (n != 1 && n > 0) {
				if (n % 2 == 0) {
					println("The number is even so we divide it by 2: " + n / 2);
					n = n / 2;
				} else {
					println("The number is odd so we multiply by 3 and add 1: " + (3 * n + 1));
					n = 3 * n + 1;
				}
				/*
				 * we use variable "m" to keep track of how many operations it
				 * takes before the sequence terminates
				 */
				m++;
			}
			println("It took " + m + " operations to reach 1");
		}
	}
}
