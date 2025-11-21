package Day28;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

public class Maxproduct {
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		List<Product> read = new ReadJsonFile().ReadFile();

//		int electronics =0;

//		for(int i=0;i<read.size();i++) {
//		int mencloth = 0, jewelery = 0, electronics = 0, womencloth = 0;
//		for (Product reads : read) {
//
////					if(reads.getCategory().equals("electronics")) {
////						electronics++;
////					}
//
//			switch (reads.getCategory()) {
//			case "electronics":
//				electronics++;
//				break;
//			case "men's clothing":
//				mencloth++;
//				break;
//			case "women's clothing":
//				womencloth++;
//				break;
//			case "jewelery":
//				jewelery++;
//			}
//
//		}
//
//		System.out.println("Total Electronic has:" + electronics + " Products ");
//		System.out.println("Total Men's Cloth has:" + mencloth + " Products ");
//		System.out.println("Total Women Cloth has:"+womencloth + " Products");
//		System.out.println("Total Jewelery has:"+jewelery + " Products");
		
//		read.stream().map(prod -> prod.getTitle()).forEach(System.out::println);
		
		read.stream().filter(prod -> prod.getPrice()>=100).map(product->product.getTitle()).forEach(System.out::println);
	}

}
