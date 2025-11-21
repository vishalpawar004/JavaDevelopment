package Day20;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class WriteObjectFromFile  {
	public static void main(String[] args) throws IOException {
		String fileName="Myfolder2/file3.txt";
		students s1=new students("Virat",18,78.5);
		
		FileOutputStream fos=new FileOutputStream(fileName);
		
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		
		oos.writeObject(s1);
		fos.close();
		oos.close();
		
		System.out.println("Object Written to file");

		}
	
	}

