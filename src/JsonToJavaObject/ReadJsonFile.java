package JsonToJavaObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadJsonFile {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapping = new ObjectMapper();
		List<UserEmployee> userE = null;
		try {
			userE = mapping.readValue(new File("D:\\Eclipse(Java)\\firstjava\\Myfolder\\UserEmployee.json"),
					new TypeReference<List<UserEmployee>>() {
					});
		} catch (FileNotFoundException ex) {
			System.out.println(ex.getMessage());
		}

		try {
			
			
				for(UserEmployee user:userE) {
//					if(user.getAddress().getCity().equals("Gwenborough")) {
						System.out.println("Id:"+user.getId()+"\nName:"+user.getName()+ " \nCity:"+user.getAddress().getCity()+" \nCompany Name:"+user.getCompany().getName());
						System.out.println("\n");
//					}
						
				}
			
			
			
		}catch(NullPointerException ex) {
			System.out.println(ex.getMessage());
		}

	}
}
