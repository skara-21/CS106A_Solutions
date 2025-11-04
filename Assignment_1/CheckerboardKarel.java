/*
 * File: CheckerboardKarel.java
 * ----------------------------
 * When you finish writing it, the CheckerboardKarel class should draw
 * a checkerboard using beepers, as described in Assignment 1.  You
 * should make sure that your program works for all of the sample
 * worlds supplied in the starter folder.
 */
import stanford.karel.*;
public class CheckerboardKarel extends SuperKarel {
	public void run() {
		/*
		 * Karel draws a checkerboard pattern using beepers
		 * Precondition: Karel stands on 1x1 block, facing East.
		 * There are no walls or beepers in the world, Karel has infinite number of beepers in the bag.
		 */
		putBeeper();
		if(frontIsClear()) {
		while(frontIsClear()) {
		fillOddLine();
		moveUpOdd();
		fillEvenLine();
		moveUpEven();
	}
		}
		//this part is for the instance when the world has 1xn shape.
		else{
			turnLeft();
			while(frontIsClear()){
				moveForward();
				if(frontIsClear()) {
				moveForward();
				putBeeper();
			}
			}
		}
	}
	private void moveUpEven() {
		/*
		 * Precondition: Karel stands at the beginning of a row, facing North.
		 * Postcondition: Karel stands at the beggining of the next row, on a block containing a beeper, facing East.
		 */
		if(frontIsClear()) {
		if(noBeepersPresent()) {
			moveForward();
			putBeeper();
			turnLeft();
			turnAround();
		}
		else {
			moveForward();
			turnLeft();
			turnAround();
			moveForward();
			putBeeper();
		}
		}
	}
	private void fillEvenLine() {
		/*
		 * Precondition: Karel stands on a block containing a beeper, facing West.
		 * There are no walls or beepers present on the row.
		 * Postcondition: Karel stands at the beginning of a row, facing North.
		 */
		while(facingWest()) {
			moveForward();
			if(frontIsClear()) {
			moveForward();
			putBeeper();
		}
			else{
				turnRight();
			}
		}
	}
	private void moveUpOdd() {
		/*
		 * Precondition: Karel stands at the end of a row, facing North.
		 * Postcondition: Karel stands at the end of the next row, on a block containing a beeper, facing West.
		 */
		if(frontIsClear()) {
		if(noBeepersPresent()) {
			moveForward();
			putBeeper();
			turnRight();
			turnAround();
		}
		else {
			moveForward();
			turnRight();
			turnAround();
			moveForward();
			putBeeper();
		}
		}
	}
	private void fillOddLine() {
		/*
		 * Precondition: Karel stands on a block containing a beeper, facing East.
		 * There are no walls or beepers present on the row.
		 * Postcondition: Karel stands at the end of a row, facing North.
		 */
		while(facingEast()) {
			moveForward();
			if(frontIsClear()) {
			moveForward();
			putBeeper();
		}
			else{
				turnLeft();
			}
		}
	}
	private void moveForward() {
		// Karel moves if front is clear
		if(frontIsClear()) {
			move();
		}
	}
}