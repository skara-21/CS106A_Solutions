
/*
 * File: HangmanLexicon.java
 * -------------------------
 * This file contains a stub implementation of the HangmanLexicon
 * class that you will reimplement for Part III of the assignment.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import acmx.export.java.util.ArrayList;

public class HangmanLexicon {
	private BufferedReader givi = null;
	private ArrayList mywords = new ArrayList();

	// returns the size of the array so the word can be randomly chosen from the
	// list
	public int getWordCount() {
		return mywords.size();
	}

	// gets the word from the array at a given index and returns it to the game
	public String getWord(int index) {
		return (String) mywords.get(index);

	}

	/*
	 * when the class object is initialized new buffered reader reads the
	 * HangmanLexicon file and adds each word to the array list
	 */
	public HangmanLexicon() {
		String word = "";
		try {
			givi = new BufferedReader(new FileReader("HangmanLexicon.txt"));
			word = givi.readLine();
			while (word != null) {
				mywords.add(word);
				word = givi.readLine();
			}
			givi.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}