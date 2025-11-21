package Day32;

import java.util.HashMap;
import java.util.Map;

public class HashmapDemo2 {
	
	public static void main(String[] args) {
		Map<String,Integer>  hashmap= new HashMap();
		
		String sentance = "My name is Alice Pune is a good city and Clean city";
		
		String[] str = sentance.split(" ");
		
		for(String ch:str) {
			
			hashmap.put(ch,hashmap.getOrDefault(ch, 0)+1);
		}
		System.out.println(hashmap);
	}
}