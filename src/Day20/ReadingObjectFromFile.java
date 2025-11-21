package Day20;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ReadingObjectFromFile {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		String file = "Myfolder2/file3.txt";
		students s1 = null;
		
		FileInputStream fs = new FileInputStream(file);
		ObjectInputStream ois = new ObjectInputStream(fs);
		
		s1 = (students) ois.readObject();
		fs.close();
		ois.close();
		System.out.println(s1);
	}
}
