
/*
 * File: Breakout.java
 * -------------------
 * Name:
 * Section Leader:
 * 
 * This file will eventually implement the game of Breakout.
 */

import acm.graphics.*;
import acm.program.*;
import acm.util.*;
import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class Breakout extends GraphicsProgram {

	/** Width and height of application window in pixels */
	public static final int APPLICATION_WIDTH = 400;
	public static final int APPLICATION_HEIGHT = 600;

	/** Dimensions of game board (usually the same) */
	private static final int WIDTH = APPLICATION_WIDTH;
	private static final int HEIGHT = APPLICATION_HEIGHT;

	/** Dimensions of the paddle */
	private static final int PADDLE_WIDTH = 60;
	private static final int PADDLE_HEIGHT = 10;

	/** Offset of the paddle up from the bottom */
	private static final int PADDLE_Y_OFFSET = 30;

	/** Number of bricks per row */
	private static final int NBRICKS_PER_ROW = 1;

	/** Number of rows of bricks */
	private static final int NBRICK_ROWS = 1;

	/** Separation between bricks */
	private static final int BRICK_SEP = 4;

	/** Width of a brick */
	private static final int BRICK_WIDTH = (WIDTH - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;

	/** Height of a brick */
	private static final int BRICK_HEIGHT = 8;

	/** Radius of the ball in pixels */
	private static final int BALL_RADIUS = 10;

	/** Offset of the top brick row from the top */
	private static final int BRICK_Y_OFFSET = 70;

	/** Number of turns */
	private static final int NTURNS = 3;
	/** how many points are added to your score for breaking one brick */
	private static final int BRICK_BREAKING_SCORE = 10;
	// *my global variables*/
	private GRect paddle = new GRect(PADDLE_WIDTH, PADDLE_HEIGHT);
	private GOval ball = new GOval(2 * BALL_RADIUS, 2 * BALL_RADIUS);
	private int remainingBricks = NBRICKS_PER_ROW * NBRICK_ROWS;
	private int remainingTurns = NTURNS;
	private GLabel total = new GLabel("Points: 0");
	// *my instance variables*/
	private double vx;
	private double vy;
	private GObject gobj;
	// random generator whose name is givi(hope u don't mind. I promise he's
	// very nice)
	RandomGenerator givi = RandomGenerator.getInstance();

	/* Method: run() */
	/** Runs the Breakout program. */
	/*
	 * initialization includes setting canvas sizes, drawing the setup(bricks,
	 * paddle, ball) and adding mouse listeners to ensure that the player will
	 * be able to run the game later
	 */
	public void init() {
		setSize(WIDTH, HEIGHT);
		drawGame();
		addMouseListeners();
	}

	/*
	 * run method waits for the player to click the "app" before starting the
	 * game
	 */
	public void run() {
		/* You fill this in, along with any subsidiary methods */
		waitForClick();
		startGame();
	}

	/*
	 * in this method I define the velocity of the ball. For the y component of
	 * ball's velocity its the magnitude is always 3 , however, the direction
	 * can change. For the x component we use random generator to generate real
	 * numbers between 1 and 3 and we also use random generator to generate a
	 * boolean variable and reversing the direction of the ball on x-axis half
	 * the time. while loop moves the ball using velocities mentioned above. in
	 * it we also define two new double variables which are x and y components
	 * of the ball. after that we have two methods, one for checking how ball
	 * interacts with other objects on canvas and other one for checking its
	 * location to see if it has passed the canvas.
	 */
	private void startGame() {
		vy = 3;
		// DISCLAIMER! this part of the code is taken from the hand out
		vx = givi.nextDouble(1.0, 3.0);
		if (givi.nextBoolean(0.5)) {
			vx = -vx;
		}
		// until here
		while (remainingTurns > 0) {
			ball.move(vx, vy);
			pause(20);
			double x = ball.getX();
			double y = ball.getY();
			checkForCollision(x, y);
			checkBallLocation(y);
		}

	}

	/*
	 * this method receives y coordinate of the ball, checks if the ball has
	 * passed the paddle and if it is so removes it from the canvas and adds it
	 * again, this "if" also subtracts 1 from the remaining turns and restarts
	 * the game iff remaining turns are not zero
	 */
	private void checkBallLocation(double y) {
		if (y > HEIGHT - PADDLE_Y_OFFSET) {
			remove(ball);
			add(ball, WIDTH / 2 - BALL_RADIUS, HEIGHT / 2 - BALL_RADIUS);
			ball.setFilled(true);
			remainingTurns--;
			checkTurns();
		}

	}

	/*
	 * this method checks how many turns are remaining and if it equals zero
	 * notifies the player that they have lost otherwise it waits for the player
	 * to click the canvas and the ball starts moving
	 */
	private void checkTurns() {
		if (remainingTurns == 0) {
			removeAll();
			int score=((NBRICKS_PER_ROW * NBRICK_ROWS - remainingBricks) * BRICK_BREAKING_SCORE);
			GLabel results=new GLabel("You scored total of "+score+" Points!");
			GLabel loser = new GLabel("You Lost!");
			loser.setFont(new Font("Dialog", Font.BOLD, 15));
			results.setFont(new Font("Dialog", Font.BOLD, 15));
			double rw=results.getWidth();
			double ra=results.getAscent();
			double lw = loser.getWidth();
			double la = loser.getAscent();
			add(results,(double)WIDTH/2-rw/2,HEIGHT/2+la/2+ra/2);
			add(loser, (double)WIDTH / 2 - lw / 2, HEIGHT / 2 - la / 2);
		} else {
			remove(getElementAt((remainingTurns) * PADDLE_Y_OFFSET, HEIGHT - PADDLE_Y_OFFSET / 2));
			waitForClick();
		}
	}

	/*
	 * this method checks where the ball is and reverses its velocity
	 * accordingly it takes into account that moving on the y axis the ball
	 * might encounter the canvas border and the paddle it also checks if ball
	 * is colliding with bricks
	 */
	private void checkForCollision(double x, double y) {
		if (x > WIDTH - 2 * BALL_RADIUS || x < 0) {
			vx = -vx;
		}
		if (y < 0 || getElementAt(x + 2 * BALL_RADIUS, y + 2 * BALL_RADIUS) == paddle) {
			vy = -vy;
		}
		checkForBrickCollision(x, y);
	}

	/*
	 * this method receives x and y coordinates of the ball. first "if" contains
	 * a boolean method(more about it later) which also sets instance variable
	 * gobj to the object the ball is colliding with, then the y coordinate of
	 * the gobj is checked and if its location is higher on the y axis than the
	 * paddle's it removes the object at that location and subtracts 1 from the
	 * number of remaining bricks
	 */
	private void checkForBrickCollision(double x, double y) {
		if (collide(x, y)) {
			double y1 = gobj.getY();
			if (y1 < HEIGHT - PADDLE_Y_OFFSET - PADDLE_HEIGHT) {
				remove(getElementAt(gobj.getX(), gobj.getY()));
				scoreCounter();
				gobj = null;
				vy = -vy;
				remainingBricks--;
				checkBrickNumber();
			}
		}
	}
/*
 * this method counts how many bricks player has broken and displays the score accordingly
 */
	private void scoreCounter() {
		remove(total);
		total = new GLabel("Points: " + (NBRICKS_PER_ROW * NBRICK_ROWS - remainingBricks+1) * BRICK_BREAKING_SCORE);
		total.setFont(new Font("Dialog",Font.BOLD,15));
		double th = total.getAscent();
		double tw = total.getWidth();
		add(total, (double)WIDTH - tw, HEIGHT - th / 2);

	}

	/*
	 * this easy method just checks if the player broke all the bricks and if so
	 * removes the ball and the paddle and displays the winner text
	 */
	private void checkBrickNumber() {
		if (remainingBricks == 0) {
			removeAll();
			int score=((NBRICKS_PER_ROW * NBRICK_ROWS - remainingBricks) * BRICK_BREAKING_SCORE);
			GLabel winner = new GLabel("Congratulations!You Won!");
			GLabel results=new GLabel("You scored total of "+score+" Points!");
			results.setFont(new Font("Dialog", Font.BOLD, 15));
			winner.setFont(new Font("Dialog", Font.BOLD, 15));
			double ww = winner.getWidth();
			double wa = winner.getAscent();
			double rw=results.getWidth();
			double ra=results.getAscent();
			add(results,(double)WIDTH/2-rw/2,HEIGHT/2+wa/2+ra/2);
			add(winner, (double)WIDTH / 2 - ww / 2, HEIGHT / 2 - wa / 2);
		}

	}

	/*
	 * this method checks if any of the four corners of the ball is colliding
	 * with a GObject other than the paddle and if so it sets an instance
	 * variable gobj equal to the element the ball is "colliding" with and
	 * returns true, otherwise it returns false
	 */
	private boolean collide(double x, double y) {
		if (getElementAt(x, y) != null && getElementAt(x, y) != paddle) {
			gobj = getElementAt(x, y);
			return true;
		}
		if (getElementAt(x + 2 * BALL_RADIUS, y) != null && getElementAt(x + 2 * BALL_RADIUS, y) != paddle) {
			gobj = getElementAt(x + 2 * BALL_RADIUS, y);
			return true;

		}
		if (getElementAt(x, y + 2 * BALL_RADIUS) != null && getElementAt(x, y + 2 * BALL_RADIUS) != paddle) {
			gobj = getElementAt(x, y + 2 * BALL_RADIUS);
			return true;
		}
		if (getElementAt(x + 2 * BALL_RADIUS, y + 2 * BALL_RADIUS) != null
				&& getElementAt(x + 2 * BALL_RADIUS, y + 2 * BALL_RADIUS) != paddle) {
			gobj = getElementAt(x + 2 * BALL_RADIUS, y + 2 * BALL_RADIUS);
			return true;
		}
		return false;
	}

	/*
	 * this method makes sure the player can interact with the game
	 * somehow(:DD). it keeps track of the mouse x coordinate and changes the
	 * paddle's x coordinate to that value so it creates an illusion that the
	 * paddle is following the mouse. This will continue until the player wins
	 * by breaking all the bricks or loses by using up all the turns
	 */
	public void mouseMoved(MouseEvent e) {
		if (remainingTurns > 0 && remainingBricks > 0) {
			double x = e.getX();
			if (x <= WIDTH - PADDLE_WIDTH && x >= 0) {
				add(paddle, x, HEIGHT - PADDLE_Y_OFFSET - PADDLE_HEIGHT);
			}
		}
	}

	/*
	 * this method draws the brick rows and other two components of the game
	 * which are the paddle and the ball
	 */
	private void drawGame() {
		for (int i = 0; i < NBRICK_ROWS; i++) {
			int y = BRICK_Y_OFFSET + i * (BRICK_HEIGHT + BRICK_SEP);
			for (int m = 0; m < NBRICKS_PER_ROW; m++) {
				int x = BRICK_SEP / 2 + m * (BRICK_SEP + BRICK_WIDTH);
				GRect brick = new GRect(BRICK_WIDTH, BRICK_HEIGHT);
				brick.setFilled(true);
				brick.setColor(chooseColor(i));
				add(brick, x, y);
			}
		}
		add(ball, WIDTH / 2 - BALL_RADIUS, HEIGHT / 2 - BALL_RADIUS);
		ball.setFilled(true);
		add(paddle, WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_Y_OFFSET - PADDLE_HEIGHT);
		paddle.setFilled(true);
		for (int i = 0; i < NTURNS; i++) {
			GHeart lives = new GHeart(PADDLE_Y_OFFSET);
			add(lives, i * PADDLE_Y_OFFSET, HEIGHT - PADDLE_Y_OFFSET);
		}
		total.setFont(new Font("Dialog", Font.BOLD, 15));
		double th = total.getAscent();
		double tw = total.getWidth();
		add(total, WIDTH - tw, HEIGHT - th / 2);
	}

	/*
	 * this method makes sure that if the configuration of the game is changed
	 * (number of bricks) they still get colored using the same sequence
	 */
	private Color chooseColor(int i) {
		Color c = Color.BLACK;
		if (i % 10 == 0 || i % 10 == 1) {
			c = Color.RED;
		}
		if (i % 10 == 2 || i % 10 == 3) {
			c = Color.ORANGE;
		}
		if (i % 10 == 4 || i % 10 == 5) {
			c = Color.YELLOW;
		}
		if (i % 10 == 6 || i % 10 == 7) {
			c = Color.GREEN;
		}
		if (i % 10 == 8 || i % 10 == 9) {
			c = Color.CYAN;
		}
		return c;
	}

}
