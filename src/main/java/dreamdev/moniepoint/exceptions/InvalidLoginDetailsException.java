package dreamdev.moniepoint.exceptions;

public class InvalidLoginDetailsException extends RuntimeException {
  public InvalidLoginDetailsException(String message) {
    super(message);
  }
}
