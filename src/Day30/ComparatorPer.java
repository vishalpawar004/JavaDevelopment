package Day30;

import java.util.Comparator;

public class ComparatorPer implements Comparator<Students> {

	@Override
	public int compare(Students s1, Students s2) {
		if(s1.getPer()>s2.getPer()) {
			return 1;
			
		}else if(s1.getPer()>s2.getPer()) {
			return -1;
			
		}else {
			return 0;
		}
		
	}

	
}
