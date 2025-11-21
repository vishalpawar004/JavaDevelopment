package Day30;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class ObjectSet {
	public static void main(String[] args) {
		Students s1 = new Students(18,"virat",98.5);
		Students s2 = new Students(19,"rohit",89.7);
		Students s3 = new Students(15,"Uv",56.4);
		
		Set<Students> StudentAtendence = new TreeSet(new ComparatorRoll());
		StudentAtendence.add(s1);
		StudentAtendence.add(s2);
		StudentAtendence.add(s3);
		System.out.println(StudentAtendence );
		Set<Students> StudentResult = new TreeSet(new ComparatorPer());
		StudentResult.add(s1);
		StudentResult.add(s2);
		StudentResult.add(s3);
		System.out.println(StudentResult );

	}
}
