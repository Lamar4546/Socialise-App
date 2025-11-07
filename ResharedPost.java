package project;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project.enums.PostAudience;

public class ResharedPost extends Post {

	private int linksTo; // cannot be owned by the same user

	public ResharedPost(PostAudience whoCanSee, int linksTo) {
		super(whoCanSee);
		this.linksTo = linksTo;
	}

	public int getLinksTo() {
		return linksTo;
	}

	@Override
	public String toString() {
		return "Post [postID=" + postID + ", whoCanSee=" + whoCanSee.getDescription() + ", contents= reshare of post with ID:" + linksTo + ", popularityScore="
				+ popularityScore + ", upVoters=" + upVoters.size() + ", downVoters=" + downVoters.size() + "]";
	}

	@Override
	public JPanel display() {
		JPanel resharePanel = new JPanel();
		resharePanel.setLayout(new BorderLayout());
		resharePanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

		// add content of the Reshared Post
		JLabel contentLabel = new JLabel("Content: "+ this.getPostID());
		JLabel audienceLabel = new JLabel("Audience: " + this.sharedWith().toString());
		JLabel popularityLabel = new JLabel("Popularity: " + this.getPopularityScore());
		JLabel resharedFromLabel = new JLabel("Reshared From: Post ID " + this.getPostID());

		//add Labels to the panel
		JPanel infoPanel = new JPanel();
		infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
		infoPanel.add(contentLabel);
		infoPanel.add(audienceLabel);
		infoPanel.add(popularityLabel);
		infoPanel.add(resharedFromLabel);

		resharePanel.add(infoPanel, BorderLayout.CENTER);

		return resharePanel;
	}

	@Override
	protected boolean hasImage() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'hasImage'");
	}
	
	
}
