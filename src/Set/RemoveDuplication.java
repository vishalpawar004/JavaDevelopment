package Set;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplication {
	public static void main(String[] args) {
		
		List<String> list = new ArrayList(Arrays.asList("mango","banana","apple","mango","banana"));
		
		Set<String> hashset = new HashSet(list);
		
		System.out.println(list);
		System.out.println(hashset);
	}

}
