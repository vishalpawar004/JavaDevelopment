package Day25;

public class tast2 {

	public static void main(String[] args) {
		int height[] = {1,8,6,2,5,4,8,3,7};
		
		int maxWater = calculatemaxWater(height);
		System.out.println(maxWater);
		
	}

	private static int calculatemaxWater(int[] height) {
		
		int left =0;
		int right =height.length-1;
		
		int maxWater =0;
		
		while(left<=right)
		{
			int heights=Math.min(height[left], height[right]);
			
			int width=right-left;
			int water=width*heights;
			
//			System.out.println("Height"+heights);
//		
//			System.out.println("width:"+width);
//			
//			System.out.println("water:"+water);
			maxWater=Math.max(maxWater, water);
//			System.out.println("Max Water:"+maxWater);
			
			if(left<right)
				left++;
			else
				right--;
		}
		
		return maxWater;
		
		
	}
}
