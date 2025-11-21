package Day7;

public class login {
	 
	 private String password ;
	 private int atmpin;
	 public String email;
	
	 
	 public void setAtmpin(int atmpin) {
		 this.atmpin = atmpin;
	 }
	 public int getAtmpin() {
		 return this.atmpin;
	 }
	 
	 public void setPassword(String password) {
		 this.password = password;
	 }
	 public String getPassword() {
		 return this.password;
	 }
	@Override
	public String toString() {
		return "login [password=" + password + ", atmpin=" + atmpin + ", email=" + email + "]";
	}
	 
	 
}

