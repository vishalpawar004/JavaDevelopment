package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class writeFileHandling {
	public static void main(String[] args) {
		String file = "Myfolder2/file2.txt";
		
		try {
			FileWriter fr = new FileWriter(file,true);
			fr.write("I am FullStack");
			fr.append(" Developer  in Java");
			fr.close();
			System.out.println("File to written");
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
	}
	
}
