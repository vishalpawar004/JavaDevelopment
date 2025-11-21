package Contruction;

public class Book {
//	Write a Java program to create a class called "Book" with instance variables title, author, and price.
//	Implement a default constructor and two parameterized constructors:
//
//		One constructor takes title and author as parameters.
//		The other constructor takes title, author, and price as parameters.
//		Print the values of the variables for each constructor.

	
	public String title ;
	public String author;
	private int price;
	
	Book(){}
	
	Book(String title,String author){
		this.title = title;
		this.author  = author;
		
	}
	
	Book(int Price,String title,String author){
		this.price = Price;
		this.title = title;
		this.author = author;
		
		
	}
	
	
	public void Display() {
		System.out.println("****Book***");
		System.out.println("Title : "+ this.title);
		System.out.println("Author : "+this.author);
		System.out.println("Price : "+this.price);
	}
	

}
