package firstjava;

public class Common_element {
	public static void main(String[] args) {
		String str[]= {"abs","hyu","tit","pti"};
		String atr[] = {"abs","gyu","tit","iuy"};
		
		for(int i=0;i<str.length;i++) {
			for(int j=0;j<atr.length;j++) {
				if(str[i].equals(atr[j])) {
					System.out.println("Duplicate in two Array:"+str[i]);
				}
			}
		}
	}

}
