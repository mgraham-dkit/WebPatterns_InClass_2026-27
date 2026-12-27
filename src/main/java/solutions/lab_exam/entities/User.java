package solutions.lab_exam.entities;

import java.util.Objects;

public record User (int userId, String username, String password, boolean isAdmin){
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;
        return userId == user.userId;
    }

    @Override
    public int hashCode() {
        return userId;
    }

    public boolean deepEquals(Object o){
        if(!(o instanceof User u)){
            return false;
        }

        if(this.userId != u.userId){
            return false;
        }

        if(!Objects.equals(this.isAdmin, u.isAdmin)){
            return false;
        }

        if(!Objects.equals(this.username.toLowerCase(), u.username.toLowerCase())){
            return false;
        }

        if(!Objects.equals(this.password, u.password)){
            return false;
        }

        return true;
    }
}
