package firstjava;

public class special {
	
	static boolean  container(int[] arr,int item) {
		for(int num:arr) {
			if(num==item) {
				return true;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
//		Write a Java program to test if an array contains a specific value.
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the Size:");
//		int n = sc.nextInt();
//		System.out.println("Enter the Element:");
		int arr[] = {  1789, 2035, 1899, 1456, 2013, 
			    1458, 2458, 1254, 1472, 2365, 
			    1456, 2265, 1457, 2456};
	
		System.out.println(container(arr,2013));
		System.out.println(container(arr,2015));
	}   

}
