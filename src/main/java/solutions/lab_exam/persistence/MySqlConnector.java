package solutions.lab_exam.persistence;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.exceptions.DatabaseConnectionException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class MySqlConnector implements Connector{
    private static final Logger LOG = LoggerFactory.getLogger(MySqlConnector.class);

    // Create variables to hold database details
    // This supports clearer intention in code, and avoids "magic" numbers/strings
    private static final String DEFAULT_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DEFAULT_URL = "jdbc:mysql://127.0.0.1:3306/";
    private static final String DEFAULT_DATABASE = "lab_exam";
    private static final String DEFAULT_USERNAME = "root";
    private static final String DEFAULT_PASSWORD = "";

    private Properties properties;
    private Connection conn;

    public MySqlConnector(String propertiesFilename){
        properties = new Properties();
        try {
            InputStream rootPath =
                    Thread.currentThread().getContextClassLoader().getResourceAsStream(propertiesFilename);
            if (rootPath == null) {
                throw new IOException("Could not open stream to properties file \"" + propertiesFilename + "\"");
            }
            // Load in all key-value pairs from properties file
            properties.load(rootPath);
        }catch(IOException e){
            System.out.println("An exception occurred when attempting to load properties from \"" + propertiesFilename + "\": " + e.getMessage());

            LOG.error("Error: {}", e.getMessage());
        }
    }

    public MySqlConnector(Connection connection) {
        this.conn = connection;
    }

    public Connection getConnection(){
        // If we already have a connection, use that one (this ensures it's shared)
        if (conn != null) {
            return conn;
        }
        String driver = properties.getProperty("driver", DEFAULT_DRIVER);
        String url = properties.getProperty("url", DEFAULT_URL);
        String database = properties.getProperty("database", DEFAULT_DATABASE);
        String username = properties.getProperty("username", DEFAULT_USERNAME);
        String password = properties.getProperty("password", DEFAULT_PASSWORD);

        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url+database, username, password);
        }catch(SQLException e){
            LOG.error("Connection could not be established - incorrect URL or database not switched on. \n Exception:" +
                    " {}", e.getMessage());
            throw new DatabaseConnectionException("Connection could not be established - incorrect URL or " +
                    "database not switched on", e);
        }catch(ClassNotFoundException e){
            LOG.error("Driver files have not been loaded. Please check pom driver dependencies details. \n Exception:" +
                    " {}", e.getMessage());
            throw new DatabaseConnectionException("Connection could not be established due to driver issues", e);
        }

        return conn;
    }

    public void freeConnection(){
        if(conn != null){
            try{
                conn.close();
                conn = null;
            }catch (SQLException e){
                LOG.error("An exception occurred when attempting to close the connection to the database \n " +
                        "Exception:" +
                        " {}", e.getMessage());
            }
        }
    }

    public void disableConnectionAutoCommit() {
        if (conn != null) {
            try {
                conn.setAutoCommit(false);
            } catch (SQLException e) {
                LOG.error("An exception occurred when attempting to set autocommit to false. \nException: {}",
                        e.getMessage());
            }
        }
    }
}
