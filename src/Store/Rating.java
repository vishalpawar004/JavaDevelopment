package Store;

public class Rating {

//	"rating": {
//	      "rate": 3.9,
//	      "count": 120
//	    }
	
	double rate;
	int count;
	
	
	public Rating(double rate, int count) {
		
		this.rate = rate;
		this.count = count;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	@Override
	public String toString() {
		return "Rating [rate=" + rate + ", count=" + count + "]";
	}
	
	
}
