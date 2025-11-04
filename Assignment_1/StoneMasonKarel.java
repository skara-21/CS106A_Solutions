/*
 * File: StoneMasonKarel.java
 * --------------------------
 * The StoneMasonKarel subclass as it appears here does nothing.
 * When you finish writing it, it should solve the "repair the quad"
 * problem from Assignment 1.  In addition to editing the program,
 * you should be sure to edit this comment so that it no longer
 * indicates that the program does nothing.
 */
import stanford.karel.*;
public class StoneMasonKarel extends SuperKarel {
	public void run() {
		//This program fixes damaged columns
		fixColumns();
	}
	private void fixColumns() {
		/*
		 * Precondition: Karel stands on 1x1 block, facing East.
		 * Columns are separated from each other by 4 blocks.
		 * Last column is located at the end on the world.
		 * Precondition: Karel stands at the bottom of last column(fixed), facing East.
		 */
		while(frontIsClear()) {
		buildColumn();
		moveToNextOne();
		}
		buildColumn();
	}			
	private void buildColumn() {
		/*
		 * Precondition: Karel stands at the bottom of the column that needs fixing, facing East.
		 * Postcondition: Karel stands at the bottom of the fixed column, facing East.
		 */
		turnLeft();
		if(noBeepersPresent())
			{
			putBeeper();
			}
		while(frontIsClear()) {
			if(noBeepersPresent()) {
				putBeeper();
				move();
			}
			else {
				move();
			}
			if(noBeepersPresent()) {
				putBeeper();
			}
	}
		//Karel is at the top of the column, facing North.
		turnAround();
		while(frontIsClear()) {
			move();
		}
		turnLeft();
	}
	private void moveToNextOne() {
		// This function moves Karel 4 times

		for (int i=0; i<4; i++) {
			move();
		}
	}
}
