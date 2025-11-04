
/*
 * File: ProgramHierarchy.java
 * Name: 
 * Section Leader: 
 * ---------------------------
 * This file is the starter file for the ProgramHierarchy problem.
 */

import acm.graphics.*;
import acm.program.*;
import java.awt.*;

public class ProgramHierarchy extends GraphicsProgram {
	private static final double BOX_WIDTH = 150;
	private static final double BOX_HEIGHT = 40;

	public void run() {
		drawDiagram();
	}

	/*
	 * this method draws a hierarchy of java programs in the center of canvas
	 */
	private void drawDiagram() {
		drawBoxes();
		drawLines();
		addLabels();
	}

	/*
	 * this method creates labels with our desired texts main point for its
	 * existence is to help organize the code(since this method has no return
	 * value) and in case of any errors in the spelling make it easier for us to
	 * find it
	 */
	private void addLabels() {
		double W = getWidth();
		double H = getHeight();
		GLabel b1 = new GLabel("Program");
		double w1 = b1.getWidth();
		double h1 = b1.getAscent();
		GLabel b2 = new GLabel("GraphicsProgram");
		double w2 = b2.getWidth();
		double h2 = b2.getAscent();
		GLabel b3 = new GLabel("ConsoleProgram");
		double w3 = b3.getWidth();
		double h3 = b3.getAscent();
		GLabel b4 = new GLabel("DialogProgram");
		double w4 = b4.getWidth();
		double h4 = b4.getAscent();
		add(b1, W / 2 - w1 / 2, H / 2 - h1);
		add(b2, W / 2 - 6 * BOX_WIDTH / 5 - w2 / 2, H / 2 + 2 * BOX_HEIGHT - h2);
		add(b3, W / 2 - w3 / 2, H / 2 + 2 * BOX_HEIGHT - h3);
		add(b4, W / 2 + 6 * BOX_WIDTH / 5 - w4 / 2, H / 2 + 2 * BOX_HEIGHT - h4);
	}

	/*
	 * this method draws particular lines for our program it is mostly used for
	 * organization and to easily correct errors
	 */
	private void drawLines() {
		double W = getWidth();
		double H = getHeight();
		GLine k1 = new GLine(0, 0, 0, BOX_HEIGHT);
		GLine k2 = new GLine(0, 0, 6 * BOX_WIDTH / 5, BOX_HEIGHT);
		GLine k3 = new GLine(W / 2, 0, 6 * BOX_WIDTH / 5, BOX_HEIGHT);
		add(k1, W / 2, H / 2);
		add(k2, W / 2, H / 2);
		add(k3, W / 2, H / 2);
	}

	/*
	 * this method draws boxes for our diagram
	 */
	private void drawBoxes() {
		double W = getWidth();
		double H = getHeight();
		GRect box1 = new GRect(BOX_WIDTH, BOX_HEIGHT);
		GRect box2 = new GRect(BOX_WIDTH, BOX_HEIGHT);
		GRect box3 = new GRect(BOX_WIDTH, BOX_HEIGHT);
		GRect box4 = new GRect(BOX_WIDTH, BOX_HEIGHT);
		add(box1, W / 2 - BOX_WIDTH / 2, H / 2 - BOX_HEIGHT);
		add(box2, W / 2 - BOX_WIDTH / 2, H / 2 + BOX_HEIGHT);
		add(box3, W / 2 - BOX_WIDTH / 2 - BOX_WIDTH - BOX_WIDTH / 5, H / 2 + BOX_HEIGHT);
		add(box4, W / 2 - BOX_WIDTH / 2 + BOX_WIDTH + BOX_WIDTH / 5, H / 2 + BOX_HEIGHT);

	}
}
