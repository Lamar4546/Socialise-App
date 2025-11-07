package project.enums;

public enum PostDataType {
	Text("Text"), Image("Image");

	private String description;

	PostDataType(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

}
