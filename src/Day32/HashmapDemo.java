package Day32;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashmapDemo {

	public static void main(String[] args) {
		Map<String,Student> m100 = new HashMap();
		m100.put("First",new Student(12,"Virat",96.5));
		m100.put("Second", new Student(13,"Rahul",58.6));
		m100.put("Third",new Student(15,"Rohit",84.5));
		
		Map<String,Student> m200 = new HashMap();
		m200.put("First",new Student(21,"Hardik",65.5) );
		m200.put("Second",new Student(22,"Abd",85.5) );
		m200.put("Third",new Student(25,"Jadija",77.5) );
		
		
		List<Map<String,Student>> olympic=new ArrayList();
		olympic.add(m100);
		olympic.add(m200);
		
		
	}
}
