package InterfacePractice;

import java.util.Random;

public class Question implements SharedConstants{
	Random rand = new Random();
	int ask() {
		
		int props = (int)(100*rand.nextDouble());
		
		if(props<30)
			return NO;
		else if(props<60)
			return YES;
		else if(props<75) 
			return LATER;
		else if(props<98)
			return SOON;
		else
			return NEVER;
		
		
		
	}

}
