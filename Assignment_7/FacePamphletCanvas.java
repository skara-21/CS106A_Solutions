
/*
 * File: FacePamphletCanvas.java
 * -----------------------------
 * This class represents the canvas on which the profiles in the social
 * network are displayed.  NOTE: This class does NOT need to update the
 * display when the window is resized.
 */

import acm.graphics.*;
import java.awt.*;
import java.util.*;

public class FacePamphletCanvas extends GCanvas implements FacePamphletConstants {
	//private global variable
	private GLabel message;
	/**
	 * Constructor This method takes care of any initialization needed for the
	 * display
	 */
	public FacePamphletCanvas() {

	}

	/**
	 * This method displays a message string near the bottom of the canvas.
	 * Every time this method is called, the previously displayed message (if
	 * any) is replaced by the new message text passed in.
	 */

	public void showMessage(String msg) {
		if (message != null) {
			remove(message);
		}
		message = new GLabel(msg);
		message.setFont(MESSAGE_FONT);
		add(message, getWidth() / 2 - message.getWidth() / 2, getHeight() - BOTTOM_MESSAGE_MARGIN);
	}

	/**
	 * This method displays the given profile on the canvas. The canvas is first
	 * cleared of all existing items (including messages displayed near the
	 * bottom of the screen) and then the given profile is displayed. The
	 * profile display includes the name of the user from the profile, the
	 * corresponding image (or an indication that an image does not exist), the
	 * status of the user, and a list of the user's friends in the social
	 * network.
	 */
	public void displayProfile(FacePamphletProfile profile) {
		displayName(profile);
		displayImage(profile);
		displayStatus(profile);
		displayFriends(profile);
	}
	//displays the friend list for the given profile
	private void displayFriends(FacePamphletProfile profile) {
		if (profile != null) {
		GLabel friends = new GLabel("Friends: ");
		friends.setFont(PROFILE_FRIEND_LABEL_FONT);
		add(friends, getWidth() / 2 - friends.getWidth() / 2,
				TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN);
		Iterator maguli = profile.getFriends();
		double frmargin = 10;
		while (maguli.hasNext()) {
			GLabel friend = new GLabel((String) maguli.next());
			friend.setFont(PROFILE_FRIEND_FONT);
			add(friend, getWidth() / 2 - friends.getWidth() / 2, TOP_MARGIN
					+ (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN + frmargin + friend.getAscent());
			frmargin = frmargin + friend.getHeight();
		}
		}
	}
	//displays the status for the given profile
	private void displayStatus(FacePamphletProfile profile) {
		if (profile != null) {
		if (profile.getStatus() != "") {
			GLabel status = new GLabel(profile.getName() + " is " + profile.getStatus());
			status.setFont(PROFILE_STATUS_FONT);
			add(status, LEFT_MARGIN, TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN
					+ IMAGE_HEIGHT + STATUS_MARGIN + status.getAscent());
		} else {
			GLabel status = new GLabel("No current status");
			status.setFont(PROFILE_STATUS_FONT);
			add(status, LEFT_MARGIN, TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN
					+ IMAGE_HEIGHT + STATUS_MARGIN + status.getAscent());
		}}
	}
	//displays the name of the profile
	private void displayName(FacePamphletProfile profile) {
		if (profile != null) {
			GLabel name = new GLabel(profile.getName());
			name.setFont(PROFILE_NAME_FONT);
			name.setColor(Color.blue);
			add(name, LEFT_MARGIN, TOP_MARGIN + name.getAscent());
		}
	}
	//displays the image for the given profile
	private void displayImage(FacePamphletProfile profile) {
		if (profile != null) {
		if (profile.getImage() == null) {
			GRect image = new GRect(IMAGE_WIDTH, IMAGE_HEIGHT);
			add(image, LEFT_MARGIN, TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN);
			GLabel noimg = new GLabel("No Image");
			noimg.setFont(PROFILE_IMAGE_FONT);
			add(noimg, LEFT_MARGIN + IMAGE_WIDTH / 2 - noimg.getWidth() / 2,
					TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN + IMAGE_HEIGHT / 2
							+ noimg.getAscent() / 2);
		} else {
			GImage image = profile.getImage();
			image.setSize(IMAGE_WIDTH, IMAGE_HEIGHT);
			add(image, LEFT_MARGIN, TOP_MARGIN + (new GLabel(profile.getName()).getAscent()) + IMAGE_MARGIN);
		}
	}
	}
}
