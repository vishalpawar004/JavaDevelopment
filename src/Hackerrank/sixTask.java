package Hackerrank;

public class sixTask {

	public static void main(String[] args) {
//		input 
//		welcometojava
//		3
		
		//Output
//		ava
//		wel
		
		String str ="welcometojava";
		int k =3;
		String result =  getSmallestAndLargest(str,k);
		System.out.println(result);
		
	}

	private static String getSmallestAndLargest(String str, int k) {
		String smallest = str.substring(0,k);
		String largest = str.substring(0,k);
		
		for(int i=1;i<=str.length()-k;i++) {
			String strsub = str.substring(i,i+k);
			if(strsub.compareTo(smallest)<0) {
				smallest = strsub;
			}
			if(strsub.compareTo(largest)>0) {
				largest = strsub;
			}
		}
		return smallest + "\n"+largest;
	}
}
