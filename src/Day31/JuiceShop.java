package Day31;

import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class JuiceShop {

	public static void main(String[] args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		pq.add(5);
		pq.add(4);
		pq.add(4);
		int second = 0;
		Iterator<Integer> iter = pq.iterator();

		while (!pq.isEmpty()) {  							// not equal be empty
			int m1 = 0, m2 = 0;					
			
			m1 = pq.remove();
			if (iter.hasNext()) {
				
				m2 = pq.remove();
			}
			if(m1>0 && m2==0) {
				second+=m1;
				break;
			}
			if (m1 > 0 && m2> 0) {
				second++;
				m1--;
				m2--;
				
			}
			
			if (m1 > 0) {
				pq.add(m1);
			}
			if (m2 > 0) {
				pq.add(m2);
			}
			
		}
		System.out.println(second);

	}
}
