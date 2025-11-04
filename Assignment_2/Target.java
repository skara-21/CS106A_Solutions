
/*
 * File: Target.java
 * Name: 
 * Section Leader: 
 * -----------------
 * This file is the starter file for the Target problem.
 */

import acm.graphics.*;
import acm.program.*;
import java.awt.*;

public class Target extends GraphicsProgram {
	public void run() {
		double R1 = converter(2.54);
		double R2 = converter(1.65);
		double R3 = converter(0.76);
		double W = getWidth();
		double H = getHeight();
		GOval outer = circle(R1, Color.RED);
		GOval middle = circle(R2, Color.WHITE);
		GOval inner = circle(R3, Color.RED);
		add(outer, centerX(W / 2, R1), centerY(H / 2, R1));
		add(middle, centerX(W / 2, R2), centerY(H / 2, R2));
		add(inner, centerX(W / 2, R3), centerY(H / 2, R3));
	}

	/*
	 * this method has two inputs the coordinate of the circle center and the
	 * radius of the circle to give you the x component of where you circle
	 * should be put so that the x coordinate of its center will be on the
	 * inputed value
	 */
	private double centerX(double x, double r) {
		return x - r;
	}

	/*
	 * identically, this method takes two double values and returns the y
	 * component of where your circle should be put so that the y coordinate of
	 * its center will be on the inputed value
	 */
	private double centerY(double y, double r) {
		return y - r;

	}

	/*
	 * this method takes the radius and color of the circle (I underline CIRCLE)
	 * and returns an GOval object that has the radius you entered and is the
	 * color you entered
	 */
	private GOval circle(double R, Color color) {
		GOval circle = new GOval(2 * R, 2 * R);
		circle.setFilled(true);
		circle.setColor(color);
		return circle;

	}

	/*
	 * this method takes centimeters inputed and converts them to pixels
	 */
	private double converter(double centimeters) {
		return centimeters * 37.8;
	}
}
