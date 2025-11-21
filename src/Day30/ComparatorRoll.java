package Day30;

import java.util.Comparator;

public class ComparatorRoll implements Comparator<Students> {

	@Override
	public int compare(Students s1, Students s2) {
		if(s1.getRoll()<s2.getRoll()) {
			return 1;
		}else if(s1.getRoll()>s2.getRoll()) {
			return -1;
		}else {
			return 0;
		}
		
	}
	

}
