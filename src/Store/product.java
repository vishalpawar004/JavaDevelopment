package Store;

public class product {
//	 "id": 1,
//    "title": "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
//    "price": 109.95,
//    "description": "Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday",
//    "category": "men's clothing",
//    "image": "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
 
 int id;
 String title;
 double price;
 String description;
 String category ;
 String image;
 Rating r;
 
 
public product(int id, String title, double price, String description, String category, String image, Rating r) {

	this.id = id;
	this.title = title;
	this.price = price;
	this.description = description;
	this.category = category;
	this.image = image;
	this.r = r;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public String getImage() {
	return image;
}
public void setImage(String image) {
	this.image = image;
}
public Rating getR() {
	return r;
}
public void setR(Rating r) {
	this.r = r;
}
@Override
public String toString() {
	return "product [id=" + id + ", title=" + title + ", price=" + price + ", description=" + description
			+ ", category=" + category + ", image=" + image + ", r=" + r + "]";
}
 
 
}
