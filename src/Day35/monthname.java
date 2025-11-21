package Day35;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class monthname {
	public static void main(String[] args) {
		List<String> list =new  ArrayList(Arrays.asList("January", "February", "March", "April", "May"," June", "July", "August", "September", 
														"October"," November","December"));
		
//		list.stream().map(s ->s.toUpperCase()).forEach((s)->System.out.println(s));
		
		List<String> allcap = list.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(allcap);
		
		List<Integer> allength = list.stream().map(s->s.length()).collect(Collectors.toList());
		System.out.println(allength);
		
		
		
	}

}
