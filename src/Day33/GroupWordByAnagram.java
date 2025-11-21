package Day33;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupWordByAnagram {
	public static void main(String[] args) {
		String sentance = "listen bca note tone abc silent cab enot apple";
		
		Collection<List<String>> result =	Anagram(sentance);
		System.out.println(result);
	}

	private static Collection<List<String>> Anagram(String sentance) {
		String arr[] = sentance.split(" ");
		Map<String ,List<String>> hashmap = new HashMap();
		for(String word:arr) {
			char[] ch = word.toCharArray();
			Arrays.sort(ch);
			String key = new String(ch);
			hashmap.putIfAbsent(key, new ArrayList());
			
			hashmap.get(key).add(word);
			
			
		}
//		System.out.println(hashmap.values());
		
		return hashmap.values();
		
	}

}
