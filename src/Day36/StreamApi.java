package Day36;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamApi {
	public static void main(String[] args) {
		List<String> month = new ArrayList<>(Arrays.asList("January", "Februrary", "March", "April", "May", "June",
				"July", "August", "September", "October", "November", "December"));

		Map<Boolean, List<String>> hashmap1 = month.stream()
				.collect(Collectors.partitioningBy(months -> months.length() >= 5));
//		List<String> hashmap2 = month.stream().collect(Collectors.partitioningBy(months->months.length()>=5)).get(true);
//		System.out.println(hashmap2);

		Map<Integer, List<String>> hashmap3 = month.stream().collect(Collectors.groupingBy(months -> months.length()));

//		System.out.println(hashmap3.values());

//		month.stream().forEach(months->System.out.println("I Like "+months));
//		month.stream().forEach(System.out::println);

		List<String> group = new ArrayList(
				Arrays.asList("silent", "listen", "note", "tone", "cab", "abc", "bac", "apple"));

		Map<String, List<String>> anagrams = group.stream().collect(Collectors.groupingBy(word -> {
			char arr[] = word.toCharArray();
			Arrays.sort(arr);
			return new String(arr);

		}));
//		System.out.println(anagrams.values());
		
		Map<String,List<String>> angram2 = group.stream().collect(Collectors.groupingBy(StreamApi::genratedapi));
		System.out.println(angram2.values());
		
	
		
		
	}

	public static String genratedapi(String str) {
		
		char arr[] = str.toCharArray();
		Arrays.sort(arr);
				
				return new String(arr);
	}
}
