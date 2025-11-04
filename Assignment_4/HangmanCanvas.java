
/*
 * File: HangmanCanvas.java
 * ------------------------
 * This file keeps track of the Hangman display.
 */

import java.awt.Font;

import acm.graphics.*;

public class HangmanCanvas extends GCanvas {
	private String usedChars = "";
	private GLabel progress = new GLabel("");
	private boolean started = false;

	/** Resets the display so that only the scaffold appears */
	public void reset() {
		if (started) {
			removeAll();
			started=false;
		}
		GLine scaffold = new GLine(0, 0, 0, SCAFFOLD_HEIGHT);
		add(scaffold, getWidth() / 2 - BEAM_LENGTH, getHeight() / 2 - SUM / 2);
		GLine beam = new GLine(0, 0, BEAM_LENGTH, 0);
		add(beam, getWidth() / 2 - BEAM_LENGTH, getHeight() / 2 - SUM / 2);
		GLine rope = new GLine(0, 0, 0, ROPE_LENGTH);
		add(rope, getWidth() / 2, getHeight() / 2 - SUM / 2);
		progress = new GLabel("");
		add(progress);
		usedChars = "";
	}

	/**
	 * Updates the word on the screen to correspond to the current state of the
	 * game. The argument string shows what letters have been guessed so far;
	 * unguessed letters are indicated by hyphens.
	 */
	public void displayWord(String word) {
		started = true;
		remove(progress);
		progress = new GLabel(word);
		progress.setFont(new Font("Dialog", Font.BOLD, 15));
		add(progress, getWidth() / 2 - BEAM_LENGTH / 2, getHeight() / 2 - SUM / 2 + SCAFFOLD_HEIGHT + 30);
	}

	/**
	 * Updates the display to correspond to an incorrect guess by the user.
	 * Calling this method causes the next body part to appear on the scaffold
	 * and adds the letter to the list of incorrect guesses that appears at the
	 * bottom of the window.
	 */
	public void noteIncorrectGuess(char letter) {
		usedChars += letter;
		GLabel letters = new GLabel(usedChars);
		letters.setFont(new Font("Dialog", Font.BOLD, 15));
		add(letters, getWidth() / 2 + BEAM_LENGTH / 2, getHeight() / 2 - SUM / 2 + SCAFFOLD_HEIGHT + 30);
		int length = usedChars.length();
		add(paintMan(length - 1));

	}

	/*
	 * this method displays the man that is to be hanged if we don't win the
	 * game it receives the length of incorrectly guessed characters string and
	 * acts accordingly
	 */
	private GObject paintMan(int length) {
		switch (length) {
		case 0:
			GOval head = new GOval(2 * HEAD_RADIUS, 2 * HEAD_RADIUS);
			add(head, getWidth() / 2 - HEAD_RADIUS, getHeight() / 2 - SUM / 2 + ROPE_LENGTH);
			return head;
		case 1:
			GLine body = new GLine(0, 0, 0, BODY_LENGTH);
			add(body, getWidth() / 2, getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS);
			return body;
		case 2:
			GLine luarm = new GLine(0, 0, UPPER_ARM_LENGTH, 0);
			add(luarm, getWidth() / 2,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + ARM_OFFSET_FROM_HEAD);
			GLine llarm = new GLine(0, 0, 0, LOWER_ARM_LENGTH);
			add(llarm, getWidth() / 2 + UPPER_ARM_LENGTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + ARM_OFFSET_FROM_HEAD);
			return luarm;
		case 3:
			GLine ruarm = new GLine(UPPER_ARM_LENGTH, 0, 0, 0);
			add(ruarm, getWidth() / 2,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + ARM_OFFSET_FROM_HEAD);
			GLine rlarm = new GLine(0, 0, 0, LOWER_ARM_LENGTH);
			add(rlarm, getWidth() / 2 - UPPER_ARM_LENGTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + ARM_OFFSET_FROM_HEAD);
			return ruarm;
		case 4:
			GLine lhip = new GLine(0, 0, HIP_WIDTH, 0);
			add(lhip, getWidth() / 2, getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH);
			GLine lleg = new GLine(0, 0, 0, LEG_LENGTH);
			add(lleg, getWidth() / 2 + HIP_WIDTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH);
			return lhip;
		case 5:
			GLine rhip = new GLine(0, 0, HIP_WIDTH, 0);
			add(rhip, getWidth() / 2 - HIP_WIDTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH);
			GLine rleg = new GLine(0, 0, 0, LEG_LENGTH);
			add(rleg, getWidth() / 2 - HIP_WIDTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH);
			return rhip;
		case 6:
			GLine lfoot = new GLine(0, 0, FOOT_LENGTH, 0);
			add(lfoot, getWidth() / 2 + HIP_WIDTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH + LEG_LENGTH);
			return lfoot;
		case 7:
			GLine rfoot = new GLine(FOOT_LENGTH, 0, 0, 0);
			add(rfoot, getWidth() / 2 - HIP_WIDTH,
					getHeight() / 2 - SUM / 2 + ROPE_LENGTH + 2 * HEAD_RADIUS + BODY_LENGTH + LEG_LENGTH);
			return rfoot;
		default:
			return null;

		}
	}

	/* Constants for the simple version of the picture (in pixels) */
	private static final int SCAFFOLD_HEIGHT = 360;
	private static final int BEAM_LENGTH = 144;
	private static final int ROPE_LENGTH = 18;
	private static final int HEAD_RADIUS = 36;
	private static final int BODY_LENGTH = 144;
	private static final int ARM_OFFSET_FROM_HEAD = 28;
	private static final int UPPER_ARM_LENGTH = 72;
	private static final int LOWER_ARM_LENGTH = 44;
	private static final int HIP_WIDTH = 36;
	private static final int LEG_LENGTH = 108;
	private static final int FOOT_LENGTH = 28;
	private static final int SUM = 2 * HEAD_RADIUS + BODY_LENGTH + LEG_LENGTH;

}
