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
        return false;
    }
}
