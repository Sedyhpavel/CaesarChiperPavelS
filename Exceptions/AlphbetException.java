package Exceptions;

public class AlphbetException extends RuntimeException {
  public AlphbetException(String message) {
    super(message);
  }

  public AlphbetException(String message, Throwable throwable) {
    super(message, throwable);
  }
}
