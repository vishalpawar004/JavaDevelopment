package Day32;

import java.util.HashMap;
import java.util.Map;

public class HashmapEvenorOdd {

	public static void main(String[] args) {
		int arr[] = { 11,12,13,14,15};
		Map<String, Integer> hashmap = new HashMap();

		for (int num : arr) {
			if (num % 2 == 0) {
				hashmap.put("even", hashmap.getOrDefault("even", 0) + 1);
			} else {
				hashmap.put("odd", hashmap.getOrDefault("odd", 0) + 1);
			}
		}
		System.out.println(hashmap);

	}
}
