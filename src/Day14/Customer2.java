package Day14;

public class Customer2 {
	
	private String username;
	private String password;
	public Customer2() {}

	public Customer2(String username,String password) {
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
	
	@Override
	public String toString() {
		return "Customer2 [username=" + username + ", password=" + password + "]";
	}
	
	public boolean login(String user,String pass) {
		if(user.equals(this.getUsername()) && pass.equals(this.getPassword()))
			return true;
		else
			return false;
	}
}
