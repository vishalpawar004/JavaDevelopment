package Day32;

import java.util.HashMap;
import java.util.Map;

public class GroupWordByThereLength {

	public static void main(String[] args) {
		String sentance = "one two three four five six seven";

		String arr[] = sentance.split(" ");

		Map<String, Integer> hashmap = new HashMap();
		Map<String, Integer> hashmap2 = new HashMap();
		Map<String, Integer> hashmap3 = new HashMap();
		System.out.println(sentance);

		for (String n : arr) {

			if (n.length() == 3) {
				hashmap.put(n, n.length());
			}

			else if (n.length() == 4) {
				hashmap2.put(n, n.length());

			} else if (n.length() == 5) {
				hashmap3.put(n, n.length());

			}
		}

		System.out.println("3: " + hashmap.keySet());

		System.out.println("4: " + hashmap2.keySet());

		System.out.println("5: " + hashmap3.keySet());

	}
}
