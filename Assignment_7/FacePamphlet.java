
/* 
 * File: FacePamphlet.java
 * -----------------------
 * When it is finished, this program will implement a basic social network
 * management system.
 */

import acm.program.*;
import acm.graphics.*;
import acm.util.*;
import java.awt.event.*;
import javax.swing.*;

public class FacePamphlet extends Program implements FacePamphletConstants {
	// private instance variables;
	private FacePamphletCanvas canvas;
	private FacePamphletDatabase data;
	private JTextField name;
	private JTextField status;
	private JTextField picture;
	private JTextField friend;
	// private global variable
	private String currentProfile = "";

	/**
	 * This method has the responsibility for initializing the interactors in
	 * the application, and taking care of any other initialization that needs
	 * to be performed.
	 */
	public void init() {
		canvas = new FacePamphletCanvas();
		add(canvas);
		data = new FacePamphletDatabase();
		createLayout();
	}

	// draws the layout of the interactors for the user
	private void createLayout() {
		add(new JLabel("Name"), NORTH);
		name = new JTextField(TEXT_FIELD_SIZE);
		name.addActionListener(this);
		add(name, NORTH);
		add(new JButton("Add"), NORTH);
		add(new JButton("Delete"), NORTH);
		add(new JButton("Lookup"), NORTH);
		status = new JTextField(TEXT_FIELD_SIZE);
		status.addActionListener(this);
		add(status, WEST);
		add(new JButton(STATUS), WEST);
		add(new JLabel(EMPTY_LABEL_TEXT), WEST);
		picture = new JTextField(TEXT_FIELD_SIZE);
		picture.addActionListener(this);
		add(picture, WEST);
		add(new JButton(PICTURE), WEST);
		add(new JLabel(EMPTY_LABEL_TEXT), WEST);
		friend = new JTextField(TEXT_FIELD_SIZE);
		friend.addActionListener(this);
		add(friend, WEST);
		add(new JButton(FRIEND), WEST);
		addActionListeners();
	}

	/**
	 * This class is responsible for detecting when the buttons are clicked or
	 * interactors are used, so you will have to add code to respond to these
	 * actions.
	 */
	public void actionPerformed(ActionEvent e) {
		String message = "";
		if (e.getActionCommand().equals("Add")) {
			if (!data.containsProfile(name.getText())) {
				currentProfile = name.getText();
				FacePamphletProfile newProf = new FacePamphletProfile(currentProfile);
				data.addProfile(newProf);
				name.setText("");
				message = "New profile created";
			} else {
				currentProfile = name.getText();
				name.setText("");
				message = "A profile with a name " + currentProfile + " already exists";
			}
			canvas.removeAll();
			canvas.displayProfile(data.getProfile(currentProfile));
			canvas.showMessage(message);
		}
		if (e.getActionCommand().equals("Delete")) {
			if (data.containsProfile(name.getText())) {
				data.deleteProfile(name.getText());
				message = "Profile deleted";
			} else {
				message = "A profile with the name " + name.getText() + " does not exist";
			}
			canvas.removeAll();
			currentProfile = "";
			canvas.displayProfile(data.getProfile(currentProfile));
			name.setText("");
			canvas.showMessage(message);
		}
		if (e.getActionCommand().equals("Lookup")) {
			if (data.containsProfile(name.getText())) {
				currentProfile = name.getText();
				message = "Displaying " + currentProfile;
			} else {
				currentProfile = "";
				message = "A profile with the name " + name.getText() + " does not exist";
			}
			canvas.removeAll();
			canvas.displayProfile(data.getProfile(currentProfile));
			name.setText("");
			canvas.showMessage(message);
		}
		if (e.getActionCommand().equals(STATUS) || e.getSource().equals(status)) {
			if (data.containsProfile(currentProfile)) {
				data.getProfile(currentProfile).setStatus(status.getText());
				canvas.removeAll();
				canvas.displayProfile(data.getProfile(currentProfile));
				canvas.showMessage("Status updated to " + status.getText());
			} else {
				canvas.showMessage("Please select a profile to change status");
			}
			status.setText("");
		}
		if (e.getActionCommand().equals(PICTURE) || e.getSource().equals(picture)) {
			if (data.containsProfile(currentProfile)) {
				GImage image = null;
				try {
					image = new GImage(picture.getText());
					data.getProfile(currentProfile).setImage(image);
					canvas.removeAll();
					canvas.displayProfile(data.getProfile(currentProfile));
					canvas.showMessage("Picture updated");
				} catch (ErrorException ex) {
					canvas.showMessage("Unable to open image file " + picture.getText());
				}
			} else {
				canvas.showMessage("Please select a profile to change picture");
			}
			picture.setText("");
		}
		if (e.getActionCommand().equals(FRIEND) || e.getSource().equals(friend)) {
			if (data.containsProfile(currentProfile)) {
				if (data.containsProfile(friend.getText())) {
					while (data.getProfile(currentProfile).getFriends().hasNext()) {
						if (data.getProfile(currentProfile).getFriends().next() == friend.getText()) {
							canvas.showMessage(currentProfile + " already has " + friend.getText() + " as a friend");
						}
					}
					data.getProfile(currentProfile).addFriend(friend.getText());
					data.getProfile(friend.getText()).addFriend(currentProfile);
					canvas.removeAll();
					canvas.displayProfile(data.getProfile(currentProfile));
					canvas.showMessage(friend.getText() + " added as a friend");
				} else {
					canvas.showMessage(friend.getText() + " doesn't exist");
				}
			} else {
				canvas.showMessage("Please select a profile to add a friend");
			}
			friend.setText("");
		}
	}

}
