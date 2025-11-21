package CompanyJsontoJava;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;

public class TotalLanguageSpeaking {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		List<Dump> dumps = new ReadJsonFile().readFile();

		int Sindhi = 0, Uyghur = 0, Galician = 0, Maltese = 0, Sesotho = 0, Hindi = 0, Bosnian = 0, Icelandic = 0,
				Setswana = 0, isiZulu = 0;
		for (Dump dump : dumps) {
			switch (dump.getLanguage()) {
			case "Sindhi":
				Sindhi++;
				break;
			case "Uyghur":
				Uyghur++;
				break;
			case "Galician":
				Galician++;
				break;
			case "Maltese":
				Maltese++;
				break;
			case "Sesotho sa Leboa":
				Sesotho++;
				break;
			case "Hindi":
				Hindi++;
				break;
			case "Bosnian":
				Bosnian++;
				break;
			case "Icelandic":
				Icelandic++;
				break;
			case "Setswana":
				Setswana++;
				break;
			case "isiZulu":
				isiZulu++;
				break;
				
			}
		}
		System.out.println("total user:"+dumps.size());
		System.out.println("Total Speak in Hindi Language:"+Hindi);
		System.out.println("Total Speak in Sindhi Language:"+Sindhi);
		System.out.println("Total Speak in isiZulu Language:"+isiZulu);
		System.out.println("Total Speak in Setswana Language:"+Setswana);
		System.out.println("Total Speak in Icelandic Language:"+Icelandic);
		System.out.println("Total Speak in Bosnian Language:"+Bosnian);
		System.out.println("Total Speak in Sesotho sa Leboa Language:"+Sesotho);
		System.out.println("Total Speak in Maltese Language:"+Maltese);
		System.out.println("Total Speak in Galician Language:"+Galician);
		System.out.println("Total Speak in Maltese Language:"+Uyghur);
	}
}
