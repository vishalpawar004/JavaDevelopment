package CompanyJsontoJava;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadJsonFile {

	public static List<Dump> readFile() throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		
		List<Dump> dump = null;
		try {

			dump = mapper.readValue(new File("D:\\Eclipse(Java)\\firstjava\\Myfolder\\Dump.json"),
					
					new TypeReference<List<Dump>>() {});
			
		}catch(FileNotFoundException ex) {
			System.out.println(ex.getMessage());
		}
		return dump;
		
//		int lang = 0;
//		
//		for(Dump dumps:dump) {
//			if(dumps.getLanguage().equals("Hindi")) {
//				lang++;
//			}
//		}
//		System.out.println("Total speaking Hindi:"+lang);
	}
}
