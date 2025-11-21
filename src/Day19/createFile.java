package Day19;

import java.io.File;

public class createFile {

	public static void main(String[] args) {
		File file = new File("Myfolder");
		if(!file.exists()) {
			file.mkdir();
		}
		System.out.println("Folder is created");

	}

}
