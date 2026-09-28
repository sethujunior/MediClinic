package cput.ac.za.factory;

import cput.ac.za.domain.*;

public class UserFactory {
    public static User createUser(long userID, String username, String password, Role role) {

        return new User.Builder()
                .setUserID(userID)
                .setUsername(username)
                .setPassword(password)
                .setRole(role)
                .build();
    }

}
