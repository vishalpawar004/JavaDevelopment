package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class statencefseach {
	public static void main(String[] args) {
		String file = "myfolder2/file2.txt";
		FileReader fr = null;
	
		readfile(file,fr);
		
	}

	private static void readfile(String file, FileReader fr) {
		try {
			fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line = br.readLine();
			int count =0;
			String search = "developer";
			int index;
			System.out.println(line);
			line =line.toLowerCase();
			search =search.toLowerCase();
			int ans = SearchSentence(count,search,line);
			System.out.println("count :"+ans);
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
	}

	private static int SearchSentence(int count, String search, String line) {
		int index;
		int startindex =0;
		do {
			index = line.indexOf(search,startindex);
			
			if(index!=-1) {
				count++;
				startindex = index+search.length();
			}
			
		}while(index!=-1);
		return count;
	}
}
