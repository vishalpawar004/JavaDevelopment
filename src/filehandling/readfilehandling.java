package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class readfilehandling {
	
	public static void main(String[] args) {
		String file="myfolder2/file2.txt";
		FileReader fr = null;
		try {
			 fr = new FileReader(file);
			 BufferedReader br = new BufferedReader(fr);
			 
			 String line = br.readLine();
			 System.out.println(line);
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
