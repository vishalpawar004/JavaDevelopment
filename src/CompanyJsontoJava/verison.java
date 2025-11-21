package CompanyJsontoJava;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

public class verison {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		List<Dump> dump = new ReadJsonFile().readFile();
		
		double maxver =5.0;
		int size=0;
		for(Dump dumps:dump) {
			if(dumps.getVersion()<maxver) {
//				maxver = dumps.getVersion();
//				System.out.println("Name:"+dumps.getName()+"\nVersion:"+dumps.getVersion());
				size++;
				
			}
		}
		System.out.println(" Version Greater than 5.0 is : "+size);
//		System.out.println("Max Verison:"+maxver);
	}
}
