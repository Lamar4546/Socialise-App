package project;

import java.util.ArrayList;
import java.util.Comparator;

import project.enums.PageAlgorithm;
import project.enums.PostAudience;

public class Socialise {
	private String socialsName; // cannot be empty. at least 8 characters long. must be checked before calling
								// constructor.
	private PageAlgorithm pageSort; // cannot be null. must be checked before calling constructor.
	private User whoIsLoggedIn;
	private ArrayList<User> members;
	private ArrayList<Post> posts;

	public Socialise(String socialsName, PageAlgorithm pageSort) {
		this.socialsName = socialsName;
		this.pageSort = pageSort;
		this.whoIsLoggedIn = null;
		this.members = new ArrayList<User>();
		this.posts = new ArrayList<Post>();
	}

	public void addNewMember(String name, String password){  
		if (name == null || name.length() < 8){
			throw new IllegalArgumentException("Username must be at least 8 Charaters.");
		}
		if (password == null || password.length() < 8){
			throw new IllegalArgumentException("Password must be at least 8 characters.");
		}
		for(User member : members){
			if (member.getUsername().equals(name)){
				throw new IllegalArgumentException("UserName Already Exist");
			}
		}
		members.add(new User(name, password));
	}

	public void removeMember(String name){
		for(int i = 0; i < members.size(); i++){
			if(members.get(i).getUsername().equals(name)){
				members.remove(i);
				System.out.println(name + " has been removed from members. ");
				return;
			}
		}
		System.out.println("Member with the username " + name + " not found.");
	}

	public boolean isMember(String name){
		for (User member : members){
			if(member.getUsername().equals(name)){
				return true;
			}
		}
		return false;
	}

	public ArrayList<String> allMemberNames(){
		ArrayList<String> memberNames = new ArrayList<>();
		for(User member : members){
			String allNames = member.getUsername();
			memberNames.add(allNames);
		} 
		return memberNames;
	}

	public boolean login(String name, String pWord){
		for (User member : members){
			if(member.getUsername().equals(name) && member.getPassword().equals(pWord)){
				whoIsLoggedIn = member;
				return true;
			}
		}
		return false;
	}

	public boolean logOut(String name){
		if(whoIsLoggedIn != null && whoIsLoggedIn.getUsername().equals(name)){
			whoIsLoggedIn = null;
			return true;
		}
		return false;
	}

	public void logNewPost(Post pst){
		if (pst == null){
			throw new IllegalArgumentException("Post Cannot be Null");
		}
		posts.add(pst);
	}

	public void unlogPost(int pstID){
		for(int i = 0; i < posts.size(); i++){
			if(posts.get(i).getPostID() == pstID){
				posts.remove(i);
				return;
			}
		}
		System.out.println("Post " + pstID + " not found. ");
	}

	public boolean postExists(int pstID){
		for(Post post : posts){
			if(post.getPostID() == pstID){
				return true;
			}
		}
		return false;
	}

	public ArrayList<Integer> getMemberAccessiblePostIDs(String name){
		ArrayList<Integer> accessiblePostIDs = new ArrayList<>();

		User currentUser = null;
		for (User member : members){
			if (member.getUsername().equals(name)){
				currentUser = member;
				break;
				}
			}
			if(currentUser == null){
				return accessiblePostIDs;
			}
			for(int pstID : currentUser.allOwnedPostIDs()){
				accessiblePostIDs.add(pstID);
			}

			for(Post post : posts){
				PostAudience audience = post.sharedWith();
				if(audience == PostAudience.Followers){
					if(currentUser.isAFollower(name)){
						accessiblePostIDs.add(post.getPostID());

					}
				}
				else if(audience == PostAudience.Socialisers){
					accessiblePostIDs.add(post.getPostID());
				}
			}
			return accessiblePostIDs;
		}

		

	public String whoOwnPost(int pstID){
		for (User member : members){
			if(member.allOwnedPostIDs().contains(pstID)){
				return member.getUsername();
			}
		}
		return "Post owner not found";
	}

	public User whoIsLoggedIn(){
		return whoIsLoggedIn;
	}

	public ArrayList<Integer> allPostIDs(){
		ArrayList<Integer> postIDs= new ArrayList<>();
		for(Post post : posts){
			int allpost= post.getPostID();
			postIDs.add(allpost);
		} 
		return postIDs;
	}

	public ArrayList<User> getMembers(){
		return members;
	}


	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Socialise [socialsName=").append(socialsName)
			.append(", pageSort=").append(pageSort.getDescription())
			.append(", whoIsLoggedIn=").append(whoIsLoggedIn != null ? whoIsLoggedIn.getUsername() : "None")
			.append(", members=").append(members.size())
			.append(", posts=").append(posts.size())
			.append("]\n\nMembers:\n");

		for (User member : members) {
				sb.append(member.toString()).append("\n");
		}

		return sb.toString();
}


	public String getSocialsName() {
		return socialsName;
	}

	public PageAlgorithm getPageSort() {
		return pageSort;
	}

	class SortByID implements Comparator<Post> {

		public int compare(Post a, Post b) {

			return ((Integer) a.getPostID()).compareTo(b.getPostID());
		}
	}

	class SortByPopularity implements Comparator<Post> {

		public int compare(Post a, Post b) {

			return ((Integer) a.getPopularityScore()).compareTo(b.getPopularityScore());

		}
	}

}
