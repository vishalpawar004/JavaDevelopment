package Day28;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Store.product;

public class ReadJsonFile {

	static  public List<Product> ReadFile() throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		List<Product> products = null;
		try {
			products = mapper.readValue(new File("D:\\Eclipse(Java)\\firstjava\\Myfolder\\product.json"), // absolute
																											// path
					// new File("myfolder/products.json"), // relative path
					new TypeReference<List<Product>>() {
					});

		} catch (FileNotFoundException ex1) {
			System.out.println(ex1.getMessage());
		}

//		try {
//			int maxcount = 0;
//			String toppro = null;
//		for(Product product:products)
//			if(product.getRating().getCount()>maxcount) {
////				maxcount = product.getRating().getCount();
////				toppro = product.getTitle();
//				
//			}
//			System.out.println("Product Name:"+toppro);
//			System.out.println("Product Count:"+maxcount);

//			int sum = 0;
//			double count = products.size();
//			for (int i = 0; i < products.size(); i++) {
//
//				Product product = products.get(i);
//
//				if (product.getCategory().equals("electronics")) {
//					sum += product.getPrice();
//					
//				}
//				
//				
//			}
//			System.out.printf(String.format("total price :%.2f" ,sum/count));
			
//		} catch (NullPointerException ex2) {
//			System.out.println("No Data to Read");
//		}
		
		
		
		
		return products;
	}
}
