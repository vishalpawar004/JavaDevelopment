package filehandling;

import java.io.File;

public class createdFileHnadling {
	public static void main(String[] args) {
		File file = new File("Myfolder2");
		if(!file.exists()) {
			file.mkdir();
	}
		System.out.println("File is created");
		
	}
}
