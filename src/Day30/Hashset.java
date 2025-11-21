package Day30;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

public class Hashset {
public static void main(String[] args) {
	
	List<String> name = new ArrayList(Arrays.asList("Alice","Dome","John","Alice","Dome"));
	Set<Stack> st = new HashSet(Arrays.asList("Alice","Dome","John","Elice","tigher")); //take random order
	
	Set<Stack> name2 = new HashSet(name);
	System.out.println(name2);
	
//	System.out.println(st);
}
}
