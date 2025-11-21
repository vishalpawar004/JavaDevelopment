package Day24;

public class shift_start {
	
public static void main(String[] args) {
	
	int StartShift[] = {1,2,3};
	int EndShift[] = {5,6,10};
//	int TakeHours = 0;
//	int TotalHours = 0;
	int CompanyEnding [] =new int[14];
	
	
	int TotalMonitor = 0;
	
	int n = StartShift.length;
	int skipinghour = 0;
	int successhour =4;
//	
//	for(int i=0;i<StartShift.length;i++) {
//		TakeHours =   EndShift[i] - StartShift[i];
//		TotalHours += TakeHours; 
//		
//	}
	
	for(int i=0;i<n;i++) {
		for(int j=StartShift[i];j<EndShift[i];j++) {
			CompanyEnding[j] =1;
		}
	}
	
	for(int i=1;i<CompanyEnding.length;i++) {
		if(CompanyEnding[i]==1) {
			System.out.println(i+"True");
			TotalMonitor++;
		}else if(CompanyEnding[i]==0){
			System.out.println(i+"False");
			skipinghour++;
		}
	}
	
	if(skipinghour == successhour) {
		System.out.println("Mission Successfull:"+skipinghour);
	}else {
		System.out.println("Mission Fail");
	}

	


//	System.out.println("total Hours:"+TotalHours);
	System.out.println("total Monitor Hour:"+TotalMonitor);
	
	
}

}
