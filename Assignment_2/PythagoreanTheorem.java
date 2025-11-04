
/*
 * File: PythagoreanTheorem.java
 * Name: 
 * Section Leader: 
 * -----------------------------
 * This file is the starter file for the PythagoreanTheorem problem.
 */

import acm.program.*;

public class PythagoreanTheorem extends ConsoleProgram {
	public void run() {
		println("This program computes hypotenuse using Pythagorean Theorem");
		double a = readDouble("Enter a: ");
		double b = readDouble("Enter b: ");
		if (a > 0 || b > 0) {
			println("Hypotenuse is " + hypotenuse(a, b));
		} else {
			println("Please enter positive nonzero numbers!");
		}
	}

	/*
	 * this method calculates the square root from the squares of values inputed
	 */
	private double hypotenuse(double a, double b) {
		double k = (a * a) + (b * b);
		double c = Math.sqrt(k);
		return c;
	}
}
