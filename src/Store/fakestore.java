package Store;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class fakestore {

	public static void main(String[] args) {
		
		Rating rate1 = new Rating( 3.9, 120);
		Rating rate2 = new Rating( 4.1,259);
		product s1 = new product(1,
				"Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
				109.95,
				"Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday",
				"men's clothing",
				"https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
				rate1);
		
		product s2 = new product(2,
				"Mens Casual Premium Slim Fit T-Shirts ",
				22.3,
				 "Slim-fitting style, contrast raglan long sleeve, three-button henley placket, light weight & soft fabric for breathable and comfortable wearing. And Solid stitched shirts with round neck made for durability and a great fit for casual fashion wear and diehard baseball fans. The Henley style round neckline includes a three-button placket.",
				 "men's clothing",
				 "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png",
				 rate2);
		
		List<product> stores = new ArrayList(Arrays.asList(s1,s2));
		
		double maxrate = 0;
		int top = 0;
		
		double maxprice = 0;
		for(product store:stores) {
			
			if(store.getR().getRate()>maxrate) {
				maxrate = store.getR().getRate();
				top = store.getId();
				
			}
			if(store.getPrice()>maxprice) {
				maxprice = store.getPrice();
					
			}
			
		}
		System.out.println("Max Rate:"+maxrate);
		System.out.println("Detail Product id:"+top);
		System.out.println("Max price:"+maxprice);
	}
}
