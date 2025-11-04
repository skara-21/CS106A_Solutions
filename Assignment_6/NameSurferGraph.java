
/*
 * File: NameSurferGraph.java
 * ---------------------------
 * This class represents the canvas on which the graph of
 * names is drawn. This class is responsible for updating
 * (redrawing) the graphs whenever the list of entries changes or the window is resized.
 */

import acm.graphics.*;
import java.awt.event.*;
import java.util.*;
import java.awt.*;

public class NameSurferGraph extends GCanvas implements NameSurferConstants, ComponentListener {
	private static final int SIDE_MARGIN = 3;
	private ArrayList<NameSurferEntry> entries;
	private int[] ranks = new int[NDECADES];

	/**
	 * Creates a new NameSurferGraph object that displays the data.
	 */
	public NameSurferGraph() {
		addComponentListener(this);
		entries = new ArrayList<NameSurferEntry>();
	}

	// this method draws the initial grid
	private void drawGrid() {
		for (int i = 0; i < NDECADES; i++) {
			add(new GLine(0, 0, 0, getHeight()), i * getWidth() / NDECADES, 0);
			add(new GLabel((START_DECADE + i * 10) + ""), SIDE_MARGIN + i * getWidth() / NDECADES,
					getHeight() - SIDE_MARGIN);
		}
		add(new GLine(0, 0, getWidth(), 0), 0, GRAPH_MARGIN_SIZE);
		add(new GLine(0, 0, getWidth(), 0), 0, getHeight() - GRAPH_MARGIN_SIZE);
	}

	/**
	 * Clears the list of name surfer entries stored inside this class.
	 */
	public void clear() {
		entries = new ArrayList<NameSurferEntry>();
		update();
	}

	/* Method: addEntry(entry) */
	/**
	 * Adds a new NameSurferEntry to the list of entries on the display. Note
	 * that this method does not actually draw the graph, but simply stores the
	 * entry; the graph is drawn by calling update.
	 */
	public void addEntry(NameSurferEntry entry) {
		entries.add(entry);
	}

	/**
	 * Updates the display image by deleting all the graphical objects from the
	 * canvas and then reassembling the display according to the list of
	 * entries. Your application must call update after calling either clear or
	 * addEntry; update is also called whenever the size of the canvas changes.
	 */
	public void update() {
		removeAll();
		drawGrid();
		for (int i = 0; i < entries.size(); i++) {
			graphRankings(i);
		}
	}

	/*
	 * this method draws a graph according to the data given
	 */
	private void graphRankings(int m) {
		fillRanks(m);
		for (int i = 1; i < NDECADES; i++) {
			GLine line = new GLine((i - 1) * getWidth() / NDECADES, (getY(ranks[i - 1])), i * getWidth() / NDECADES,
					(getY(ranks[i])));
			line.setColor(chooseColor(m));
			add(line);
			if (ranks[i - 1] != 0) {
				GLabel name = new GLabel(entries.get(m).getName() + " " + ranks[i - 1]);
				name.setColor(chooseColor(m));
				add(name, (i - 1) * getWidth() / NDECADES, getY(ranks[i - 1]));
			} else {
				GLabel name = new GLabel(entries.get(m).getName() + " *");
				name.setColor(chooseColor(m));
				add(name, (i - 1) * getWidth() / NDECADES, getY(ranks[i - 1]));

			}
		}
	}

	// this method calculates the y coordinate for certain ranks
	private double getY(int rank) {
		if (rank == 0) {
			return getHeight() - GRAPH_MARGIN_SIZE;
		} else {
			return rank * (getHeight() - 2 * GRAPH_MARGIN_SIZE) / MAX_RANK + GRAPH_MARGIN_SIZE;
		}
	}

	// this method adds ranks for a given name using getRank method for
	// namesurferentry
	private void fillRanks(int m) {
		for (int i = 0; i < NDECADES; i++) {
			ranks[i] = entries.get(m).getRank(i);
		}
	}

	// chooses a color of the graph to make sure it is easy for the user to
	// distinguish between graphs
	private Color chooseColor(int m) {
		if (m % 4 == 1) {
			return Color.red;
		}
		if (m % 4 == 2) {
			return Color.blue;
		}
		if (m % 4 == 3) {
			return Color.yellow;
		}
		return Color.black;
	}

	/* Implementation of the ComponentListener interface */
	public void componentHidden(ComponentEvent e) {
	}

	public void componentMoved(ComponentEvent e) {
	}

	public void componentResized(ComponentEvent e) {
		update();
	}

	public void componentShown(ComponentEvent e) {
	}
}
