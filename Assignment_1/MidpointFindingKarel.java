/*
 * File: MidpointFindingKarel.java
 * -------------------------------
 * When you finish writing it, the MidpointFindingKarel class should
 * leave a beeper on the corner closest to the center of 1st Street
 * (or either of the two central corners if 1st Street has an even
 * number of corners).  Karel can put down additional beepers as it
 * looks for the midpoint, but must pick them up again before it
 * stops.  The world may be of any size, but you are allowed to
 * assume that it is at least as tall as it is wide.
 */
import stanford.karel.*;
public class MidpointFindingKarel extends SuperKarel {
	public void run() {
		// Karel puts one beeper in the center of first row in this program.
		findMid();
		putBeeper();
	}
	private void findMid() {
		//Karel finds top middle point and then descends to first row.
		turnLeft();
		while(frontIsClear()) {
			moveUp();
		}
			turnAround();
			while(frontIsClear()) {
				move();
			}
		}
	private void moveUp() {
		/*
		 * In this function Karel divides the height of the world in half, by going up 2 times until
		 * he encounters top wall.
		 */
		move();
		if(frontIsClear()) {
			move();
		}
		turnRight();
		if(frontIsClear()) {
			move();
			turnLeft();
		}
	}
}
