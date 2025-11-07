package project.enums;

public enum PostAudience {

	Followers("Only Followers"), Socialisers("Anyone in the current Socialiser");

	private String description;

	PostAudience(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}