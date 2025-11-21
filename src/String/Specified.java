package String;

public class Specified {
public static void main(String[] args) {
	String str1 = "PHP Exercises and Python Exercises";
    String str2 = "and";
    
    // Print the original string.
    System.out.println("Original String: " + str1);
    // Print the specified sequence of char values.
    System.out.println("Specified sequence of char values: " + str2);
    
    // Check if str1 contains the sequence specified in str2 and print the result.
    System.out.println(str1.contains(str2));
}
}
