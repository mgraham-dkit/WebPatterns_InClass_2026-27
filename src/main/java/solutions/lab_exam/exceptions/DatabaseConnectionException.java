package solutions.lab_exam.exceptions;

public class DatabaseConnectionException extends RuntimeException {
    public DatabaseConnectionException(String message, Throwable cause){
        super(message, cause);
    }
}
