package solutions.lab_exam.persistence;

import java.sql.Connection;

public interface Connector {
    Connection getConnection();
    void freeConnection();
    void disableConnectionAutoCommit();
}
