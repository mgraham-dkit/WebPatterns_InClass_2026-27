package solutions.lab_exam.persistence;


public interface UserDao {
    boolean login(String username, String password);
    boolean register(String username, String password);
    boolean isAdmin(int userId);
    int getUserId(String username);
}
