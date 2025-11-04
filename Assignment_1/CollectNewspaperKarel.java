/*
 * File: CollectNewspaperKarel.java
 * --------------------------------
 * At present, the CollectNewspaperKarel subclass does nothing.
 * Your job in the assignment is to add the necessary code to
 * instruct Karel to walk to the door of its house, pick up the
 * newspaper (represented by a beeper, of course), and then return
 * to its initial position in the upper left corner of the house.
 */
import stanford.karel.*;
public class CollectNewspaperKarel extends SuperKarel {
	public void run() {
		//Karel picks up newspaper outside his house
		leaveTheHouse();
		pickUpNewspaper();
		comeBackInside();
	}
	private void comeBackInside() {
		// Precondition: Karel stands outside the house, facing West.
		// Postcondition: Karel stands in the upper left corner of the house, facing East.
		while (frontIsClear()) {
			move();
		}
		turnRight();
		while (frontIsClear()) {
			move();
		}
		turnRight();
	}
	private void pickUpNewspaper() {
		//Karel picks up newspaper in this function.
		//Precondition: Karel stands on the block containing a beeper
		pickBeeper();
		turnAround();
	}
	private void leaveTheHouse() {
		// Precondition: Karel stands in the upper left corner of the house, facing East.
		// Postcondition: Karel stands at the door of the house, where newspaper is located, facing East.
		while(frontIsClear()) {
			move();
		}
		turnRight();
		while(leftIsBlocked()) {
			move();
		}
		turnLeft();
		move();
	}
}


