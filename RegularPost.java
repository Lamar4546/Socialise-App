package project;

import java.awt.Color;
import java.awt.Component;
import java.io.FileNotFoundException;
//import java.io.IOException;
import java.util.ArrayList;
import java.awt.event.*;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import project.enums.PostAudience;
import project.enums.PostDataType;
import project.enums.ReactionType;

public class RegularPost extends Post {
	private ArrayList<Content> contents; // at most one image can be in a post
	

	public RegularPost(PostAudience whoCanSee) {
		super(whoCanSee);
		contents = new ArrayList<Content>();
	}

	public void addText(String text) {
		contents.add(new Content(text));

	}

	public void addImage(String fileName) throws FileNotFoundException {
		contents.add(new Content(fileName, PostDataType.Image));

	}

	public boolean hasImage(){
		for (Content content : contents){
			if(content.getTypeOfData() == PostDataType.Image){
				return true;
			}
		}
		return false;
	}

	public ArrayList<Content> getContent(){
		return contents;
	}

	@Override
	public String toString() {
		return "Post [postID=" + postID + ", whoCanSee=" + whoCanSee.getDescription() +
					 ", contents=" + contents + ", popularityScore=" + popularityScore + 
					 ", upVoters=" + upVoters.size() + ", downVoters=" + downVoters.size() + "]";
}

	@Override
	public JPanel display() {
		 JPanel regularPostPanel = new JPanel();
		 regularPostPanel.setLayout(new BoxLayout(regularPostPanel, BoxLayout.Y_AXIS));
		 regularPostPanel.setBorder(BorderFactory.createTitledBorder("Post ID: " + postID ));

		 for(Content content : contents){
			if(content.getTypeOfData() == PostDataType.Text){
				JLabel textLabel = new JLabel(content.getData());
				textLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
				regularPostPanel.add(textLabel);
			}else if(content.getTypeOfData() == PostDataType.Image){
				try{
					ImageIcon imageIcon = new ImageIcon(content.getData());
					JLabel imageLabel = new JLabel(imageIcon);
					imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
					regularPostPanel.add(imageLabel);
				} catch(Exception e){
					JLabel errorLabel = new JLabel("Image not found: " + content.getData());
					errorLabel.setForeground(Color.RED);
					errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
					regularPostPanel.add(errorLabel);
				}

			}
		 }
		JButton upVoteButton = new JButton("Upvote");
		upVoteButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				addReaction("good", ReactionType.Upvote);
				JOptionPane.showMessageDialog(regularPostPanel, "You upvoted this post!", "Upvote", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		JButton downvoteButton = new JButton("DownVote");
		downvoteButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				addReaction("Bad", ReactionType.Upvote);
				JOptionPane.showMessageDialog(regularPostPanel, "You Downvoted this post!", "Downvote", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		JPanel buttonPanel = new JPanel();
		buttonPanel.add(upVoteButton);
		buttonPanel.add(downvoteButton);
		regularPostPanel.add(buttonPanel);
		return regularPostPanel;
	}
	

}
