package solutions.lab_exam.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.persistence.UserDao;

public class UserRepositoryImpl implements UserRepository{
    private static final Logger LOG = LoggerFactory.getLogger(UserRepositoryImpl.class);
    private UserDao userDao;

    public UserRepositoryImpl(UserDao userDao){
        if(userDao == null){
            throw new IllegalArgumentException("UserDao cannot be null");
        }

        this.userDao = userDao;
    }

    @Override
    public boolean checkUserPermissions(int userId) {
        if(userId < 0){
            throw new IllegalArgumentException("User ID must be >= 0");
        }

        LOG.info("Checking admin status for {}", userId);
        return userDao.isAdmin(userId);
    }
}
