package week11_spring_rest_application.persistence;

public interface TransactionManager {
    void begin();
    void commit();
    void rollback();
}