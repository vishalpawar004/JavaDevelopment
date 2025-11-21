package AbstractClass;

abstract class figure {
	double dim1;
	double dim2;
	
	// all parameter is specified
	figure(double a,double b){
		dim1 = a;
		dim2 = b;
		
	}
	
	//area is now an abstract method
	abstract double area();
	
	
}


