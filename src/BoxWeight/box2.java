package BoxWeight;

public class box2 {
	private double width;
	private double height;
	private double depth;
	
	// default constructor
	box2(){};
	
	
	box2(double w,double h , double d ){
		width = w;
		height =h;
		depth = d;
	}
	box2(double len){
		width = height = depth = len;
	}
	
	double volunm() {
		return width*height*depth;
	}
	
	
}
