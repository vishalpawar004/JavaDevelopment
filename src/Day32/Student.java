package Day32;

public class Student {
	 
		public int roll;
		public String name;
		public double per;
		
		
		Student(){}
		
		public Student(int r,String n,double p){
			this.name = n;
			this.per = p;
			this.roll = r;
		}

		public int getRoll() {
			return roll;
		}

		public void setRoll(int roll) {
			this.roll = roll;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public double getPer() {
			return per;
		}

		public void setPer(double per) {
			this.per = per;
		}

		@Override
		public String toString() {
			return name+","+roll+","+per;
		};
		
		

	


}
