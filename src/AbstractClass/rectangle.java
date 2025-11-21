package AbstractClass;

class rectangle extends figure {
	
	rectangle(double a,double b){
		super(a,b);
	}
	double area() {
		return dim1*dim2;
	}
}
