
/*
 * File: Pyramid.java
 * Name: 
 * Section Leader: 
 * ------------------
 * This file is the starter file for the Pyramid problem.
 * It includes definitions of the constants that match the
 * sample run in the assignment, but you should make sure
 * that changing these values causes the generated display
 * to change accordingly.
 */

import acm.graphics.*;
import acm.program.*;
import java.awt.*;

public class Pyramid extends GraphicsProgram {

	/** Width of each brick in pixels */
	private static final int BRICK_WIDTH = 30;

	/** Width of each brick in pixels */
	private static final int BRICK_HEIGHT = 12;

	/** Number of bricks in the base of the pyramid */
	private static final int BRICKS_IN_BASE = 14;

	public void run() {
		int W = getWidth();
		int H = getHeight();
		// x0 is the initial coordinate of the first brick from the left at the
		// bottom of the pyramid
		int x0 = W / 2 - BRICK_WIDTH * (BRICKS_IN_BASE / 2);
		/*
		 * The first "for" loop here determines how many rows of the pyramid
		 * have been completed for example if i=3 then we are on the third row.
		 * The second "for" loop places bricks in each row, variable n depends
		 * on outer "for" loop variable so we can reduce the number of bricks in
		 * each row.
		 */
		for (int i = 1; i <= BRICKS_IN_BASE; i++) {
			int height = H - i * BRICK_HEIGHT;
			for (int n = BRICKS_IN_BASE; n >= i; n--) {
				/*
				 * this looks a bit complicated but it's really not on the first
				 * row i=1 and n [14;1] so the second expression (part after +)
				 * ranges from: [BRICK_WIDTH; 14*BRICK_WIDTH], when we go up
				 * [3/2*BRICK_WIDTH; 27/2*BRICK_WIDTH] and so on eventually it
				 * becomes 15/2*BRICK_WIDTH
				 */
				int width = x0 + (1 - i + 2 * n) * BRICK_WIDTH / 2;
				GRect brick = new GRect(BRICK_WIDTH, BRICK_HEIGHT);
				add(brick, width, height);
			}
		}
	}

}
