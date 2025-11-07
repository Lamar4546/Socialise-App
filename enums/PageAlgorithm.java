package project.enums;

public enum PageAlgorithm {

	Popular("Popularity score, highest at the top"), Newest("Newest first!"), Oldest("Oldest first!");

	private String description;

	PageAlgorithm(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}
