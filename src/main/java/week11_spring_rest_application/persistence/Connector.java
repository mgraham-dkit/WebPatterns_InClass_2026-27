package week11_spring_rest_application.persistence;

import week11_spring_rest_application.exceptions.DatabaseConnectionException;

import java.sql.Connection;

public interface Connector {
    Connection getConnection() throws DatabaseConnectionException;
    void freeConnection();
    void disableConnectionAutoCommit();
    void commit();
    void rollback();
}
