package project;

import java.util.ArrayList;

import project.enums.PostAudience;
import project.enums.ReactionType;
import project.interfaces.Displayable;

public abstract class Post implements Displayable {

	private static int id_count = 0;
	protected int postID;
	protected PostAudience whoCanSee;
	protected int popularityScore;
	protected ArrayList<String> upVoters;
	protected ArrayList<String> downVoters;


	public Post(PostAudience whoCanSee) {
		postID = ++id_count;
		this.whoCanSee = whoCanSee;
		popularityScore = 0;
		upVoters = new ArrayList<String>();
		downVoters = new ArrayList<String>();
	}

	public boolean addReaction(String reactor, ReactionType type){
		if(reactor == null || reactor.isEmpty()){
			System.out.println("Invalid reactor.");
			return false;
		}

		switch (type) {
			case Upvote:
				if(!upVoters.contains(reactor)){
					upVoters.add(reactor);
					popularityScore++;
					return true;
				}
				break;
			case Downvote:
				if(!downVoters.contains(reactor)){
					downVoters.add(reactor);
					popularityScore--;
					return true;
				}
		
			default:
			System.out.print("Invalid reaction type");
			return false;
		}
		return false;
	}

	public boolean removeReaction(String reactor){
		if(reactor == null || reactor.isEmpty()){
			System.out.println("Invalid reactor");
			return false;
		}
		if(upVoters.remove(reactor)){
			popularityScore--;
			return true;
		}else if (downVoters.remove(reactor)){
			popularityScore++;
			return true;
		}
		return false;
	}

	public PostAudience sharedWith(){
		return whoCanSee;
	}
	public int getPostID() {
		return postID;
	}

	public int getPopularityScore() {
		return popularityScore;
	}

	protected abstract boolean hasImage();


}
