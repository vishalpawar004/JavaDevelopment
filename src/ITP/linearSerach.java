package ITP;

public class linearSerach {
	public static void main(String[] args) {
		int arr[] = {500,400,700,800,600,100};
		int search = 400; 
		 linear(arr,search);
		
	}

	private static void linear(int[] arr, int target) {
		boolean flag=false;
		int sum =0;
		for(int i=0;i<arr.length;i++) {
			sum += arr[i];
			if(sum>=target) {
				flag = true;
				System.out.println("target is achiveve day is:"+(i+1));
				break;
			}
		}
		if(flag == false) {
			System.out.println("Not found");
		}
	}
}
