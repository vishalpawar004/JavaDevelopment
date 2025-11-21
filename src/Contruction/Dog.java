package Contruction;

public class Dog {
//	Write a Java program to create a class called Dog with instance variables name and color. Implement a parameterized constructor that takes
//	 name and color as parameters
//	 and initializes the instance variables. Print the values of the variable
	
	String name ;
	String color;
	
	Dog(){}
	
	 Dog(String name,String color){
		this.name  = name;
		this.color = color;
		
	}

	public void Display() {
		System.out.println("Name"+name);
		System.out.println("Color:"+color);
	}

	
	

}
