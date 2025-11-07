package project;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import project.enums.PageAlgorithm;
import project.enums.PostAudience;
import project.enums.PostDataType;
import project.enums.ReactionType;
import project.gui.CreatePostPanel;
import project.gui.SocialiseApp;
import project.interfaces.Displayable;

public class User implements Comparable<User>, Displayable {
	private String username;// cannot be empty. at least 8 characters long. must be checked before calling
							// constructor.
	private String password; // cannot be empty. at least 8 characters long. must be checked before calling
								// constructor.
	private ArrayList<Post> owned;
	private ArrayList<ResharedPost> resharedPosts;
	private ArrayList<String> followers; // should not contain duplicated nor the this.username
	private ArrayList<String> following; // should not contain duplicates nor the this.username
	private Socialise loggedInto;

	public User(String username, String password) {
		this.username = username;
		this.password = password;
		this.owned = new ArrayList<Post>();
		this.resharedPosts = new ArrayList<ResharedPost>();
		this.followers = new ArrayList<String>();
		this.following = new ArrayList<String>();
		this.loggedInto = null;
	}

	public String getUsername(){
		return username;
	}

	public String getPassword(){
		return password;
	}

	public boolean login(String uName, String pWord, Socialise socialise){
		if (uName.equals(username) && pWord.equals(password)){
			loggedInto = socialise;
			return true;
		}
		return false;
	}
	public boolean logOut(){
		if (loggedInto != null){
			loggedInto = null;
			System.out.println(username + " has successfully logged out");
			return true;
		}else{
			System.out.println("User not currently logged in");
			return false;
		}
	}

	public boolean createRegularPost(PostAudience sharedWith, ArrayList<Content> contents){
		if (loggedInto == null){
			System.out.println("User is not logged in");
			return false;
		}

		if (contents == null || contents.isEmpty()){
			System.out.println("Post must have content.");
		}
		RegularPost newPost = new RegularPost(sharedWith);
		owned.add(newPost);
		System.out.println("Post created Successfully");
		return true;
	}

	public boolean createResharePost(PostAudience sharedWith, int postToReshareID){
		if (loggedInto == null){
			System.out.println("User is logged in.");
			return false;
		}
		if(!loggedInto.postExists(postToReshareID)){
			System.out.println("Post to reshare does not exist");
			return false;
		}
		ResharedPost thisPost = new ResharedPost(sharedWith, postToReshareID);
		owned.add(thisPost);
		System.out.println("Post reshared Successfully.");
		return true;
	}

	public ArrayList<Post> getOwnedPost(){
		return new ArrayList<>(owned);
	}

	public boolean deletePost(int pstID){
		for(int i = 0; i < owned.size(); i++){
			if(owned.get(i).getPostID()==pstID){
				owned.remove(i);
				System.out.println("Post deleted successfully.");
				return true;
			}
		}
		System.out.println("Post not found. ");
		return false;
	}

	public boolean isPostOwner(int pstID){
		for(int i = 0; i < owned.size(); i++){
			if(owned.get(i).getPostID() == pstID){
				System.out.println("User owns this post");
				return true;
			}
		}
		System.out.println("User does not own this post.");
		return false;
	}

	public PostAudience postAudience(int pstID){
		for(Post post : owned){
			if(post.getPostID() == pstID){
				return post.sharedWith();
			}
		}
		return null;
	}

	public int postPopularityID(int pstID){
		for(int i = 0; i < owned.size(); i++){
			if(owned.get(i).getPostID() == pstID){
				int postNum = owned.get(i).getPopularityScore();
				return postNum;
			}
		}
		return -1;

	}

	public String postToString(int pstID){
		for (Post post : owned){
			if(post.getPostID() == pstID){
				return post.toString();
			}
		}
		return "Post not found";
	}

	public boolean reactorToPost(int pstID, String reactor, ReactionType vote){
		for (Post post : owned){
			if(post.getPostID() == pstID){
				return post.addReaction(reactor, vote);
				
			}
		}
		return false;
	}

	public boolean unReactorToPost(int pstID, String reactor){
		for(Post post : owned){
			if(post.getPostID() == pstID){
				return post.removeReaction(reactor);
			}
		}
		return false;
	}

	public void addFollower(String name){
		if(!followers.contains(name) && !name.equals(username)){
			followers.add(name);
		}
	}

	public void removeFollower(String name){
		if(followers.contains(name)){
			followers.remove(name);
		}
	}

	public boolean isAFollower(String name){
		return followers.contains(name);
	}

	public String followerList(){
		return String.join(", ", followers);
	}

	public void startFollowing (String name){
		if(!following.contains(name) && !name.equals(username)){
			following.add(name);
		}
	}

	public void stopFollowing(String name){
		following.remove(name);
	}

	public boolean isFollowing(String name){
		return following.contains(name);
	}

	public String followgList(){
		return String.join(",", following);
	}

	public void addOwnedPost(Post post){
		if(post != null){
			owned.add(post);
		}
	}

	public ArrayList<Integer> allOwnedPostIDs(){
		ArrayList<Integer> ids = new ArrayList<>();
		for(Post post : owned){
			ids.add(post.getPostID());
		}
		return ids;
	}

	public ArrayList<Integer> allResharedPostIDs(){
		ArrayList<Integer> ids = new ArrayList<>();
		for (ResharedPost post : resharedPosts){
			ids.add(post.getPostID());
		}
		return ids;
	}

	public ArrayList<Integer> allPostWithImageIDs(){
		ArrayList<Integer> ids = new ArrayList<>();
		for(Post post : owned){
			if (post.hasImage()){
				ids.add(post.getPostID());
			}
		}
		return ids;
	}

	@Override
	public int compareTo(User o) {
		// TODO compare using username - keep in mind that the username is case sensitive
		return this.username.compareTo(o.username);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("User [username=").append(username);
		sb.append(", owned=").append(owned);
		sb.append(", followers=").append(followers.size());
		sb.append(", following=").append(following.size());
		sb.append(", loggedInto=").append(loggedInto != null ? loggedInto.getSocialsName() : "Not Logged in");
		sb.append("]");
		return sb.toString();
}

	@Override
	public JPanel display() {
		JPanel userPanel = new JPanel();
		userPanel.setLayout(new FlowLayout());

		JPanel info = new JPanel();
		info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

		JLabel UserNameLabel = new JLabel("Username: " + username);
		JLabel followerLabel = new JLabel("Followers: " + followers.size());
		JLabel followingLabel = new JLabel("Following: " + following.size());
		
		info.add(UserNameLabel);
		info.add(followerLabel);
		info.add(followingLabel);

		userPanel.add(info, BorderLayout.NORTH);

		JPanel postPanel = new JPanel();
		postPanel.setLayout(new BoxLayout(postPanel, BoxLayout.Y_AXIS));

		if(this != null){
			ArrayList<Post> userPosts = this.getOwnedPost();
			for(Post post : userPosts){
				if(post instanceof RegularPost){
					postPanel.add(((RegularPost)post).display());
				}else if(post instanceof ResharedPost){
					postPanel.add(((ResharedPost)post).display());
				}
			}
		}
		
		JScrollPane scrollPane = new JScrollPane(postPanel);
		userPanel.add(scrollPane, BorderLayout.CENTER);

		//button
		JPanel buttonPanel = new JPanel();
		JButton addUser = new JButton("Add Follower");
		JButton removeUserButt = new JButton("Remove Follower");
		

		addUser.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String newFollower = JOptionPane.showInputDialog("Enter new follower name: ");
				if(newFollower != null && !newFollower.trim().isEmpty()){
					addFollower(newFollower);
					JOptionPane.showMessageDialog(null, "Follower added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
				}else if(isAFollower(newFollower)){
					JOptionPane.showMessageDialog(null,"This user is already following you", "Error", JOptionPane.INFORMATION_MESSAGE);
				}else{
					JOptionPane.showMessageDialog(null, "Invalid Input. Please enter a valid username.");
				}
				
			}
		});

		removeUserButt.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String followerToRemove = JOptionPane.showInputDialog("Enter follower name to remove:");
				if(followerToRemove != null && !followerToRemove.trim().isEmpty()){
				removeFollower(followerToRemove);
				}else{
					JOptionPane.showMessageDialog(null, "Invalid Input. Please enter a valid name.");
				}
				
			}
		});

		



		buttonPanel.add(addUser);
		buttonPanel.add(removeUserButt);
		userPanel.add(buttonPanel, BorderLayout.SOUTH);
		userPanel.revalidate();
		userPanel.repaint();
		return userPanel;
		
	}

	

}
