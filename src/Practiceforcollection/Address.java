package Practiceforcollection;

public class Address {
	private int houseNo;
	private String housekey;
	private String city;
	
	public Address() {}
	public Address(int houseNo, String housekey, String city) {
		this.houseNo = houseNo;
		this.housekey = housekey;
		this.city = city;
	}
	public int getHouseNo() {
		return houseNo;
	}
	public void setHouseNo(int houseNo) {
		this.houseNo = houseNo;
	}
	public String getHousekey() {
		return housekey;
	}
	public void setHousekey(String housekey) {
		this.housekey = housekey;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [houseNo=" + houseNo + ", housekey=" + housekey + ", city=" + city + "]";
	}
	
	
}
