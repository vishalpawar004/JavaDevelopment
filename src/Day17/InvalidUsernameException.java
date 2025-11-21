package Day17;

public class InvalidUsernameException extends RuntimeException {
	String message;
	public InvalidUsernameException(String message) {
		super(message);
		
	}
}
