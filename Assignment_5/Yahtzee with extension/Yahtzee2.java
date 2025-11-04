
/*
 * File: Yahtzee.java
 * ------------------
 * This program will eventually play the Yahtzee game.
 */

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Arrays;

import acm.io.*;
import acm.program.*;
import acm.util.*;

public class Yahtzee2 extends GraphicsProgram implements YahtzeeConstants {
	private static final int N_TURNS = 3;
	private static final int BONUS_SCORE = 35;
	private static final int NEEDED_TO_SCORE_BONUS = 63;

	public static void main(String[] args) {
		new Yahtzee2().start(args);
	}

	public void run() {
		IODialog dialog = getDialog();
		nPlayers = dialog.readInt("Enter number of players");
		while (nPlayers > MAX_PLAYERS) {
			dialog.println("Maximum of " + MAX_PLAYERS + " players are allowed!");
			nPlayers = dialog.readInt("Enter number of players");
		}
		playerNames = new String[nPlayers];
		for (int i = 1; i <= nPlayers; i++) {
			playerNames[i - 1] = dialog.readLine("Enter name for player " + i);
		}
		display = new YahtzeeDisplay(getGCanvas(), playerNames);
		totals = new int[nPlayers][N_CATEGORIES];
		probabletotals = new int[nPlayers][N_CATEGORIES];
		changeTotals();
		dialog.println("Probable scores will be displayed with a negative sign" + "\n"
				+ " to make this game a little more enjoyable for you");
		playGame();
	}

	/*
	 * this method fills the totals matrix with -1's to ensure we can check the
	 * categories and calculate finals scores easily. it also set total scores
	 * to 0 to make sure player's total scores are fairly counted
	 */
	private void changeTotals() {
		for (int i = 0; i < totals.length; i++) {
			for (int m = 0; m < totals[i].length; m++) {
				totals[i][m] = -1;
			}
		}
		for (int i = 0; i < totals.length; i++) {
			totals[i][6] = 0;
			totals[i][7] = 0;
			totals[i][15] = 0;
			totals[i][16] = 0;
		}
	}

	private void playGame() {
		while (ContainsMinusOnes()) {
			for (int i = 1; i <= nPlayers; i++) {
				turns = N_TURNS-1;
				display.printMessage(playerNames[i - 1] + " Click 'Roll Dice' button to roll dice");
				display.waitForPlayerToClickRoll(i);
				play(i);
				// if upper score exceeds given value player receives a bonus
				if (bonus) {
					totals[i - 1][16] += BONUS_SCORE;
				}
			}
		}
		findWinner();
	}

	/*
	 * this method finds the winner if there were two or more players or just
	 * congratulates the solo player by displaying her name and score;
	 */
	private void findWinner() {
		String winner = "";
		int winnerscore = 0;
		if (nPlayers >= 2) {
			int maxtotal = 0;
			for (int i = 1; i < nPlayers; i++) {
				if (totals[i][16] > totals[i - 1][16]) {
					maxtotal = i;
				}
			}
			winner = playerNames[maxtotal];
			winnerscore = totals[maxtotal][16];
		} else {
			winner = playerNames[0];
			winnerscore = totals[0][16];
		}
		display.printMessage(
				"Congratualtions, " + winner + ", you're the winner with a total score of " + winnerscore + "!");
	}

	// by checking the minus one count we make sure every category gets selected
	// before the game is declared over
	private boolean ContainsMinusOnes() {
		int minusonecount = 0;
		for (int i = 0; i < totals.length; i++) {
			for (int m = 0; m < totals[i].length; m++) {
				if (totals[i][m] == -1) {
					minusonecount++;
				}
			}
		}
		if (minusonecount != 0) {
			return true;
		}
		return false;
	}

	private void play(int i) {
		generateDices();
		display.displayDice(dice);
		while (turns != 0) {
			display.displayDice(dice);
			displayProbableTotals(i);
			display.printMessage(playerNames[i - 1] + " You have " + (turns)
					+ " rolls left. Select dices you want to reroll or select nothing and click 'Roll Dice' button, ");
			display.waitForPlayerToSelectDice();
			// saves selected dice numbers in an array list
			ArrayList<Integer> selected = new ArrayList<Integer>();
			for (int m = 0; m < N_DICE; m++) {
				if (display.isDieSelected(m)) {
					selected.add(m);
				}
			}
			display.printMessage(playerNames[i - 1] + " Your probable scores have a negative side!");
			// if nothing has been selected player is prompted to choose a
			// category and the code stops here
			if (selected.size() == 0) {
				chooseCategory(i);
				deleteProbableTotals(i);
				return;
			}
			regenerateDice(selected);
			display.displayDice(dice);
		}
		// when player runs out of turns he is urged to choose a category
		chooseCategory(i);
		deleteProbableTotals(i);

	}

	/*
	 * this method calculates the probable scores for the player for a given set
	 * of dice and displays them for the player.
	 */
	private void displayProbableTotals(int i) {
		int score = 0;
		for (int category = 1; category <= 6; category++) {
			if (totals[i - 1][category - 1] == -1) {
				score = -calculateScore(category);
				display.updateScorecard(category, i, score);
			}
		}
		for (int category = 9; category <= 16; category++) {
			if (totals[i - 1][category - 1] == -1) {
				score = -calculateScore(category);
				display.updateScorecard(category, i, score);
				score = 0;
			}
		}
	}

	private void chooseCategory(int i) {
		display.printMessage(playerNames[i - 1] + " Please select a category");
		int category = display.waitForPlayerToSelectCategory();
		// after clicking on a category if it has already been chosen the game
		// tells the player to choose a valid category
		while (!(totals[i - 1][category - 1] == -1)) {
			display.printMessage("Please select a valid category!");
			category = display.waitForPlayerToSelectCategory();
		}
		// after category is chosen the score is calculated and the score matrix
		// gets updated for future reference
		int score = calculateScore(category);
		totals[i - 1][category - 1] = score;
		display.updateScorecard(category, i, score);
		// updates the upper total score
		if (category >= 1 && category <= 6) {
			display.updateScorecard(7, i, totals[i - 1][6] += score);
			if (totals[i - 1][6] >= NEEDED_TO_SCORE_BONUS) {
				display.updateScorecard(8, i, BONUS_SCORE);
				bonus = true;
			}
		}
		// updates the lower total score
		if (category >= 9 && category <= 15) {
			display.updateScorecard(16, i, totals[i - 1][15] += score);
		}
		// updates the total score
		display.updateScorecard(17, i, totals[i - 1][16] += score);
	}

	/*
	 * after the player has chosen the category all the previous probable scores
	 * must be deleted, this method does exactly that by setting every category
	 * score value to zero for the categories that have not been chosen
	 */
	private void deleteProbableTotals(int i) {
		for (int category = 1; category <= 6; category++) {
			if (totals[i - 1][category - 1] == -1) {
				display.updateScorecard(category, i, 0);
			} else {
				display.updateScorecard(category, i, totals[i - 1][category - 1]);
			}
		}
		for (int category = 9; category <= 16; category++) {
			if (totals[i - 1][category - 1] == -1) {
				display.updateScorecard(category, i, 0);
			} else {
				display.updateScorecard(category, i, totals[i - 1][category - 1]);
			}
		}
	}

	private int calculateScore(int category) {
		int score = 0;
		// taking advantage of the fact that category equals the score of the
		// respective dice value
		if (category >= 1 && category <= 6) {
			for (int i = 0; i < N_DICE; i++) {
				if (dice[i] == category) {
					score += category;
				}
			}
		}
		if (category >= 9 && category <= 15) {
			if (checkCategory(category)) {
				if (category == 9) {
					for (int i = 0; i < N_DICE; i++) {
						score += dice[i];
					}
				}
				if (category == 10) {
					for (int i = 0; i < N_DICE; i++) {
						score += dice[i];
					}
				}
				if (category == 11) {
					score = 25;
				}
				if (category == 12) {
					score = 30;
				}
				if (category == 13) {
					score = 40;
				}
				if (category == 14) {
					score = 50;
				}
				if (category == 15) {
					for (int i = 0; i < N_DICE; i++) {
						score += dice[i];
					}
				}
			}
		}
		return score;
	}

	/*
	 * once player selects a category this method checks if her dice
	 * configuration matches the category and if so returns true so the score
	 * can be calculated accordingly
	 */
	private boolean checkCategory(int category) {
		/*
		 * when dices get sorted only if two or more values r the same
		 * consecutively this method returns true for example: if we have an
		 * configuration 2,3,3,5,3 it will be sorted like 2,3,3,3,5 and
		 * dices[i-1]==dices[i] this statement will be true two times when i=2
		 * and 3 so the counter becomes 2 and the boolean value is true
		 */
		if (category == 9) {
			int counter = 0;
			int[] dices = new int[dice.length];
			for (int i = 0; i < dice.length; i++) {
				dices[i] = dice[i];
			}
			Arrays.sort(dices);
			for (int i = 2; i < dices.length; i++) {
				if (dices[i - 2] == dices[i - 1] && dices[i - 1] == dices[i]) {
					counter++;
				}
			}
			if (counter >= 1) {
				return true;
			}
		}
		// same goes for this one but this time we want to check 4 or
		// more consecutive values
		if (category == 10) {
			int counter = 0;
			int[] dices = new int[dice.length];
			for (int i = 0; i < dice.length; i++) {
				dices[i] = dice[i];
			}
			Arrays.sort(dices);
			for (int i = 3; i < dices.length; i++) {
				if (dices[i - 3] == dices[i - 2] && dices[i - 2] == dices[i - 1] && dices[i - 1] == dices[i]) {
					counter++;
				}
			}
			if (counter >= 1) {
				return true;
			}
		}
		// counts how many times we have different values in the dice and
		// returns true iff it equals one
		if (category == 11) {
			int[] dices = new int[dice.length];
			for (int i = 0; i < dice.length; i++) {
				dices[i] = dice[i];
			}
			Arrays.sort(dices);
			if (dices[0] != dices[1]) {
				return false;
			} else {
				if (dices[1] == dices[2] && dices[3] == dices[4]) {
					return true;
				} else {
					if (dices[2] == dices[3] && dices[3] == dices[4]) {
						return true;
					} else {
						return false;
					}
				}
			}
		}
		/*
		 * we sort the dices and check two intervals [0;3](4 total values) and
		 * [1;4](remaining 4 different values) if success is achieved the first
		 * time method returns true and stops, else it checks the second
		 * interval if we don't get the desired results that time method returns
		 * false
		 */
		if (category == 12) {
			int failcount = 0;
			int[] dices = new int[dice.length];
			for (int i = 0; i < dice.length; i++) {
				dices[i] = dice[i];
			}
			Arrays.sort(dices);
			ArrayList<Integer> dice1 = new ArrayList<Integer>();
			for (int i = 0; i < dice.length; i++) {
				dice1.add(dices[i]);
			}
			for (int i = 1; i < 4; i++) {
				if (!dice1.contains(dices[0] + i)) {
					failcount++;
				}
			}
			if (failcount == 0) {
				return true;
			}
			failcount = 0;
			for (int i = 1; i < 4; i++) {
				if (!dice1.contains(dices[1] + i)) {
					failcount++;
				}
			}
			if (failcount == 0) {
				return true;
			}
		}
		/*
		 * after sorting the dice as long as the previous number doesn't equal
		 * the next one it returns false
		 */
		if (category == 13) {
			int[] dices = new int[dice.length];
			for (int i = 0; i < dice.length; i++) {
				dices[i] = dice[i];
			}
			Arrays.sort(dices);
			for (int i = 1; i < dices.length; i++) {
				if (dices[i - 1] + 1 != dices[i]) {
					return false;
				}
			}
			return true;
		}
		if (category == 14) {
			for (int i = 1; i < dice.length; i++) {
				if (dice[i - 1] != dice[i]) {
					return false;
				}
			}
			return true;
		}
		if (category == 15) {
			return true;
		}
		return false;
	}

	// this method receives an array list of selected dices and generates new
	// values for them
	private void regenerateDice(ArrayList<Integer> selected) {
		for (int i = 0; i < selected.size(); i++) {
			int m = selected.get(i);
			dice[m] = gigi.nextInt(1, 6);
		}
		turns--;
	}

	// this method generates dices at the beginning of the game
	private void generateDices() {
		for (int i = 0; i < N_DICE; i++) {
			int m = gigi.nextInt(1, 6);
			dice[i] = m;
		}
	}

	/* Private instance variables */
	private int nPlayers;
	private String[] playerNames;
	private YahtzeeDisplay display;
	// as requested
	private RandomGenerator gigi = new RandomGenerator();
	private int[] dice = new int[N_DICE];
	private int turns;
	private int[][] totals;
	private int[][] probabletotals;
	private boolean bonus = false;

}
