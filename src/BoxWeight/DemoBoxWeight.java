package BoxWeight;

public class DemoBoxWeight {

	public static void main(String[] args) {
		Boxdemo mybox1 = new Boxdemo(10,20,15,34.3);
		double vol;
		vol  = mybox1.volumn();
		System.out.println("Volunm of Mybox is:"+vol);
		System.out.println("Weight of Mybox is:"+mybox1.weight);

	}

}
