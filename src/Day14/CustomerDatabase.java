package Day14;

public class CustomerDatabase {
	public static Customer2[] getAllCustomer() {
		 Customer2 customer1 = new Customer2("Alice","Alice123");
		Customer2 customer2 = new Customer2("John","John147");
		Customer2 customer3 = new Customer2("Gon","Gon852");
		
		Customer2 customers[] = new Customer2[3];
		
		customers[0] = customer1;
		customers[1] = customer2;
		customers[2] = customer3;	
		
		return customers;
	}
}
