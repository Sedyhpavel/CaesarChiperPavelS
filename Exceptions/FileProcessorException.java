package Exceptions;

//создаем свое собственное исключение, отнаследоваашить от RuntimeException
public class FileProcessorException extends RuntimeException {
  public FileProcessorException(String message) {
    super(message);
  }
  //конструктор прокидывает исключение
  public FileProcessorException(String message, Throwable throwable) {
    super(message, throwable);
  }
  //конструктор прокидывает исключение и ошибку
}

