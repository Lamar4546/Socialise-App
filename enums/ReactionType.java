package project.enums;

public enum ReactionType {

	Upvote("Really Like"), Downvote("Really Dislike");

	private String description;

	ReactionType(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}
