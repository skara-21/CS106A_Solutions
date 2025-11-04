
/*
 * File: NameSurfer.java
 * ---------------------
 * When it is finished, this program will implements the viewer for
 * the baby-name database described in the assignment handout.
 */

import acm.graphics.GCanvas;
import acm.program.*;
import java.awt.event.*;
import javax.swing.*;

public class NameSurfer extends Program implements NameSurferConstants {
	//instance variables
	public JTextField text;
	private NameSurferGraph graph;
	//global variable
	private NameSurferDataBase data = new NameSurferDataBase(NAMES_DATA_FILE);

	/* Method: init() */
	/**
	 * This method has the responsibility for reading in the data base and
	 * initializing the interactors at the bottom of the window.
	 */
	public void init() {
		graph = new NameSurferGraph();
		add(graph);
		createLayOut();
	}
	/*
	 * this method draws buttons and a text field so that the user can interact with the program easily
	 */
	private void createLayOut() {
		JLabel name = new JLabel("Name");
		add(name, SOUTH);
		text = new JTextField(15);
		add(text, SOUTH);
		text.addActionListener(this);
		JButton graph = new JButton("Graph");
		JButton clear = new JButton("Clear");
		add(graph, SOUTH);
		add(clear, SOUTH);
		addActionListeners();
	}

	/* Method: actionPerformed(e) */
	/**
	 * This class is responsible for detecting when the buttons are clicked, so
	 * you will have to define a method to respond to button actions.
	 */
	public void actionPerformed(ActionEvent e) {
		if (e.getActionCommand().equals("Graph")) {
			String name = text.getText();
			NameSurferEntry entry = data.findEntry(name);
			if (entry == null) {
				text.setText("");
			} else {
				graph.addEntry(entry);
				graph.update();
				text.setText("");
			}
		}
		if (e.getActionCommand().equals("Clear")) {
			graph.clear();
		}
	}
}
