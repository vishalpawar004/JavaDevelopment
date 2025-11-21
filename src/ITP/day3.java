package ITP;

public class day3 {
	
	public static void fun(int num) { // formal parameter
		num = 11;
		System.out.println(num);
	}
	
	public static void funarr(int[] arr) {  //formal parameter
		arr[0] = 50;
		System.out.println(arr[0]);
	}
	
	
	public static void main(String[] args) {
		int num = 10;
		System.out.println(num);  
		fun(num);  						//actual parameter  is of Primitive type , primitive type is pass by value, 
		System.out.println(num);		//10 call by value means changes are made on the copy the og remains intact
		
		int  arr[]= {11,12,25};
		System.out.println(arr[0]);  
		funarr(arr);					//actual parameter  is of Non Primitive type , non primitive type is pass by ref, 
		System.out.println(arr[0]); 	// 99 call by ref means changes are made on the og
	} 
}
