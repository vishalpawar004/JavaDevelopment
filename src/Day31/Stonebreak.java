package Day31;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

public class Stonebreak {
	
	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		pq.add(2);
		pq.add(8);
		pq.add(7);
		pq.add(10);
		Iterator<Integer> in = pq.iterator();
		System.out.println(pq);
		
		int first =0;
		int second = 0;
		
		while(pq.size()>1) {
			first  = pq.remove();
			if(in.hasNext()) {
				second = pq.remove();
			}
			
			if(first>second) {
				pq.add(first-second);
			}
			System.out.println(pq);
		}
		
		if(!pq.isEmpty()) {
			System.out.println("Last Stone:"+pq.peek());
		}else {
			System.out.println("No Stone Left");
		}
		
	}

}
