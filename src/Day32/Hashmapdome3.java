package Day32;

import java.util.HashMap;
import java.util.Map;

public class Hashmapdome3 {

	public static void main(String[] args) {
		String name = "ViratKholi";
		Map<Character,Integer> hashmap = new HashMap();
		String n = name.replaceAll("\\s+","").toLowerCase();
		
		for(char ch:n.toCharArray()) {
			hashmap.put(ch, hashmap.getOrDefault(ch,0)+1);
		}
		System.out.println(hashmap);
		for(char ch:n.toCharArray())
		{
			if(hashmap.get(ch) == 1)
			{
				System.out.println("Repeat Sentance:"+ch);
				break;
			}
		}
	}
}
