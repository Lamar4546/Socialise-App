package project;

import java.io.File;
import java.io.FileNotFoundException;

import project.enums.PostDataType;

public  class Content {
	private PostDataType typeOfData;
	private String data;
	
	
	public Content(String data){
		super();
		this.data = data;
		this.typeOfData = PostDataType.Text;
		
		
	}
	
	public Content(String data, PostDataType typeOfData) throws FileNotFoundException{
		super();
		this.data = data;
		this.typeOfData = typeOfData;
		if (typeOfData == PostDataType.Image)
			new File(data);
		
	}

	public PostDataType getTypeOfData() {
		return typeOfData;
	}
	
	public String getData() {
		return data;
	}

	@Override
	public String toString() {
		return "Content [typeOfData=" + typeOfData + ", data=" + data + "]";
	}

}
