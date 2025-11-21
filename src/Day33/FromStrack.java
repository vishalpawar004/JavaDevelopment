package Day33;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FromStrack {
	public static void main(String[] args) {
		String santence = "one two three four five six seven";
		Collection<Set<String>> result =	findlength(santence);
		System.out.println(result);
	}

	private static Collection<Set<String>> findlength(String santence) {
		String arr[] = santence.split(" ");
		Map<Integer,Set<String>> hashmap = new HashMap();
		
		for(String word:arr) {
			int key  = word.length();
			
			hashmap.putIfAbsent(key, new HashSet());  //[]
			hashmap.get(key).add(word);
			
		}
		
		return (hashmap.values());
		
	}

}
