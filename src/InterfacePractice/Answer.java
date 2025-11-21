package InterfacePractice;

public class Answer {
	
	public static void main(String[] args) {
		Question q = new Question();
		Askme as = new Askme();
		as.answer(q.ask());
		as.answer(q.ask());
		as.answer(q.ask());
		as.answer(q.ask());
		as.answer(q.ask());
	}

}
