package solutions.lab_exam.persistence;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.utilities.PasswordHasher;

import java.sql.*;
import java.util.Scanner;

public class UserDaoImpl implements UserDao {
    private static final Logger LOG = LoggerFactory.getLogger(UserDaoImpl.class);
    private Connector connector;

    public UserDaoImpl(Connector connector) {
        this.connector = connector;
    }

    public static void main() {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        UserDao userDao = new UserDaoImpl(connector);
        Scanner input = new Scanner(System.in);

        System.out.print("Username: ");
        String username = input.nextLine().toLowerCase();

        System.out.print("Password: ");
        String password = input.nextLine();

        boolean registered = userDao.register(username, password);
        if (registered) {
            System.out.println("Welcome to the system, " + username);
        } else {
            System.out.println("Registration failed.");
        }

        int userId = userDao.getUserId(username);
        boolean isAdmin = userDao.isAdmin(userId);
        if(isAdmin){
            System.out.println(username + " is an admin!");
        }else{
            System.out.println(username + " is a standard user");
        }
    }

    public void closeConnection() {
        connector.freeConnection();
    }

    public boolean register(String username, String password) {
        if (username == null) {
            throw new IllegalArgumentException("Cannot register with a null username");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Cannot register with a null or blank password");
        }

        Connection conn = connector.getConnection();
        String hashedPassword = PasswordHasher.hashPassword(password);

        int addedRows = 0;
        try (PreparedStatement ps =
                     conn.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)")) {
            ps.setString(1, username);
            ps.setString(2, hashedPassword);

            addedRows = ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            LOG.error("register() - Username \"{}\" unavailable", username);
        } catch (SQLException e) {
            LOG.error("register() - The SQL query could not be prepared or executed. \nException: {}", e.getMessage());
        }
        return addedRows == 1;
    }

    public boolean login(String username, String password) {
        Connection conn = connector.getConnection();

        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM users where username = ?")) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hashedPassword = rs.getString("password");
                    return PasswordHasher.verifyPassword(password, hashedPassword);
                }
                return false;
            } catch (SQLException e) {
                LOG.error("login(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
            }
        } catch (SQLException e) {
            LOG.error("login() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
        }
        return false;
    }

    public boolean isAdmin(int userId) {
        Connection conn = connector.getConnection();

        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM users where userId = ?")) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean("isAdmin");
                }
                return false;
            } catch (SQLException e) {
                LOG.error("isAdmin(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
            }
        } catch (SQLException e) {
            LOG.error("isAdmin() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
        }
        return false;
    }

    public int getUserId(String username) {
        Connection conn = connector.getConnection();

        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM users where username = ?")) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("userId");
                }
                return -1;
            } catch (SQLException e) {
                LOG.error("getUserId(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
            }
        } catch (SQLException e) {
            LOG.error("getUserId() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
        }
        return -1;
    }
}
