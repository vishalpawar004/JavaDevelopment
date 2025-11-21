package Day14;

public class Customer {
	private String username;
	private String password;
	public Customer() {}

	public Customer(String username,String password) {
		this.password = password;
		this.username = username;
	}
	public String getUsername() {
		return this.username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return this.password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
