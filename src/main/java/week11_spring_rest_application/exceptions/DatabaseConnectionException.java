package week11_spring_rest_application.exceptions;

public class DatabaseConnectionException extends RuntimeException {
    public DatabaseConnectionException(String message, Throwable cause){
        super(message, cause);
    }
}
