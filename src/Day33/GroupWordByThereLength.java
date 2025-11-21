package Day33;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GroupWordByThereLength {

	public static void main(String[] args) {
		
		String santence = "one two three four one five six seven";
		String arr[] = santence.split(" ");
		
//		Map<Integer,List<String>> hashmap = new HashMap();
		Map<Integer,Set<String>> hashmap = new HashMap(); // duplication not allow in set and HashSet
		for(String word:arr) {
			int key = word.length();
			
			hashmap.putIfAbsent(key, new HashSet() );
			hashmap.get(key).add(word);
		}
		
		System.out.println(hashmap);
	}
	
	
}
