package BoxWeight;

public class box {
	double width;
	double height;
	double depth;
	
	// construct clone of an object
	box(box ob){
		width = ob.width;
		height = ob.height;
		depth = ob.depth;
	}
	
		//construct used when all dimensions specified
	box(double w,double h,double d){
		width = w;
		height = h;
		depth = d;
		
	}
	
	//constructor used when all dimensions specified
	box(){
		width =-1;
		height = -1;
		depth = -1;
		
	}
	
	// construct used when cube is created
	box(double len){
		width = height = depth = len;
		
	}
	
	
	//
	double volumn() {
		return width*height*depth;
	}
	
	
	
}
