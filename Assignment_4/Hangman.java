
/*
 * File: Hangman.java
 * ------------------
 * This program will eventually play the Hangman game from
 * Assignment #4.
 */
import acm.graphics.*;
import acm.program.*;
import acm.util.*;
import java.awt.*;

public class Hangman extends ConsoleProgram {
	private static final int NUMBER_OF_GUESSES = 8;
	private int guesses = NUMBER_OF_GUESSES;
	private String word = "";
	private String revealedWord = "";
	private String usedChars = "";
	private HangmanCanvas canvas;
	RandomGenerator givi = RandomGenerator.getInstance();
	//In the initialization we create new canvas and add it on our window
	public void init() {
		canvas = new HangmanCanvas();
		add(canvas);
	}
	public void run() {
		while (wannaPlay()) {
			int length = word.length();
			for (int i = 0; i < length; i++) {
				revealedWord = revealedWord + "-";
			}
			println("You have to guess the following word: " + "\n" + revealedWord + "\n" + "You have " + guesses
					+ " guesses");
			playGame();
		}
	}
	/*this method does most of the work, we enter the while loop while word is not guessed and we have guesses left
	 * player enters his guess and it is checked afterwards
	 * while loop ends as soon as one of the conditions becomes false
	  */
	private void playGame(){
		while (guesses != 0 && !word.equals(revealedWord)) {
			String guess = readLine("Enter your guess: ");
			guess = guess.toUpperCase();
			if (guessCheck(guess)) {
				showLetters(guess);
				if (checkGameState()&&guesses>0) {
					println("The word is: " + revealedWord + "\n" + "You have " + guesses + " left");
				}
			}
			canvas.displayWord(revealedWord);
		}
	}
	/*
	 * this method ask player if he wants to play our game and proceeds accordingly
	 * if yes than it returns true and starts the game, if no than it displays a goodbye message
	 */
	private boolean wannaPlay() {
		String wish = readLine("Do you wanna play Hangman?" + "\n" + "If yes please enter 'yes', otherwise enter 'no' "+"\n");
		String greenLight="yes";
		String redLight="no";
		//this is here to make sure player enters a valid answer 
		while(!wish.equalsIgnoreCase(redLight)&&!wish.equalsIgnoreCase(greenLight)){
			println("Enter a valid answer!");
			wish=readLine("Do you wanna play Hangman?" + "\n" + "If yes please enter 'yes', otherwise enter 'no' "+"\n");
		}
		if (wish.equalsIgnoreCase(greenLight)) {
			canvas.reset();
			revealedWord="";
			usedChars="";
			guesses=NUMBER_OF_GUESSES;
			word=chooseWord();
			return true;
		}
		if(wish.equalsIgnoreCase(redLight)){
			println("OK! Byeeeeee");
		}
		return false;
	}
	/*
	 * this method checks the game sate, it is a boolean and if game is not finished it returns true so we continue playing
	 * and checking other aspects of the game
	 */
	private boolean checkGameState() {
		if (revealedWord.contains("-")) {
			return true;
		}
		println("Congratiulations! You guessed the word!" + "\n" + "It was: " + word);
		return false;
	}
	/*
	 * after entering a guess this method makes sure it is implemented in the game
	 * if word contains what the player guessed than it will reveal that character(s) in the word if not than player
	 * loses a guess and is prompted to enter a new guess
	 */
	private void showLetters(String guess) {
		char ch = guess.charAt(0);
		if (word.contains(guess) && !usedChars.contains(guess)) {
			int length = word.length();
			usedChars = usedChars + ch;
			for (int i = 0; i < length; i++) {
				if (ch == word.charAt(i)) {
					revealedWord = revealedWord.substring(0, i) + ch + revealedWord.substring(i + 1);
				}
			}
		} else {
			if (usedChars.contains(guess)) {
				println("You already guessed that character");
			}
			if (!word.contains(guess)) {
				canvas.noteIncorrectGuess(ch);
				guesses--;
				println("Word doesn't contain your character ");
				if(guesses==0){
					println("You Lost! the word was "+word);
				}
			}
		}
	}
	/*
	 * this method checks if the guess the player entered is a character and more importantly a letter
	 * if guess is longer than one character than it displays an error message and tells the player to enter another guess
	 */
	private boolean guessCheck(String guess) {
		if (guess.length() == 1 && 'A'<=(guess.charAt(0))&&'Z'>=(guess.charAt(0))) {
			return true;
		} else {
				println("Please enter a valid guess!");
			return false;
		}
	}
	/*
	 * using a random generator this method chooses a word for out game using HangmanLexicon class
	 */
	private String chooseWord() {
		HangmanLexicon words = new HangmanLexicon();
		int wordCount = words.getWordCount();
		int random = givi.nextInt(wordCount - 1);
		String myword = words.getWord(random);
		return myword;
	}
}
