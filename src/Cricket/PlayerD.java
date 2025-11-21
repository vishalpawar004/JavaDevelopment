package Cricket;

public class PlayerD {
	public String pname;
	public int match;
	public int pno;
	public double run;
	
	public PlayerD() {
		this.pname = "Virat";
		this.match = 145;
		this.pno = 7;
		this.run = 100562;
		
	}
	
	public PlayerD(String pn,int m,int p,double r) {
		this.match =  m;
		this.pno = p;
		this.run = r;
		this.pname = pn;
		
	}
	
	public PlayerD(PlayerD  pld) {
		this.match = pld.match;
		this.pno = pld.pno;
		this.run = pld.run;
		this.pname = pld.pname;
		
	}

	@Override
	public String toString() {
		return "PlayerD [pname=" + pname + ", match=" + match + ", pno=" + pno + ", run=" + run + "]";
	}

//	public void PlayerD(String string, int i, int j, int k) {
//		// TODO Auto-generated method stub
//		
//	}

}
