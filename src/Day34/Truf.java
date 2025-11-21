package Day34;

public interface Truf {

	public double price();
	
	public default String getCompanyName() {
		return "Kannada";
	}
	public default String getcity() {
		return "Pune";
	}
}
