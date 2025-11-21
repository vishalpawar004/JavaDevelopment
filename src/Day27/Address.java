package Day27;

public class Address {

	public int bgnumber;
	public String type;
	public String city;
	
	public Address(int bgnum,String t,String c) {
		this.bgnumber =bgnum;
		this.city = c;
		this.type =t;
	}
	
	public int getBgnumber() {
		return bgnumber;
	}
	
	
	public void setBgnumber(int bgnumber) {
		this.bgnumber = bgnumber;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [bgnumber=" + bgnumber + ", type=" + type + ", city=" + city + "]";
	}
	
	
}
