package Day19;

import java.io.FileWriter;
import java.io.IOException;

public class write {
	public static void main(String[] args) throws IOException {
		
		String fileName = "myfolder/file1.txt";
		
		FileWriter fr=new FileWriter(fileName,true); //The second argument true means append mode
													//new data will be added at the end of the file instead of overwriting it.
		
		fr.write(" Full Stack");
		fr.append(" Developer");
		fr.close();
		System.out.println("Data Written to File");
		
	
	}
}
