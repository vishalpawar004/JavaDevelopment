package Set;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class commonelement {
	public static void main(String[] args) {
//		List<String> list = new ArrayList(Arrays.asList("mango","banana","apple","mango","banana"));
		Set<Integer> set1 = new HashSet(Arrays.asList(4,6,8,7,5,3));
		Set<Integer> set2 = new HashSet(Arrays.asList(8,5,3,1,2));
		
		// create new set to store common element
		Set<Integer> common = new HashSet(set1);
		
		common.retainAll(set2);
		System.out.println(common);
		
		
		
	}

}
