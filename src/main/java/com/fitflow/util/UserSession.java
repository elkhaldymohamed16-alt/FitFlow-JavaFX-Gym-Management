package com.fitflow.util;

import com.fitflow.model.User;

// singleton class to manage user session
public class UserSession {
    private static UserSession instance;
    private User currentUser;

    private UserSession() {}

    // get singleton instance
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    // login user
    public void login(User user) {
        this.currentUser = user;
    }

    // logout user
    public void logout() {
        this.currentUser = null;
    }

    // get current logged in user
    public User getCurrentUser() {
        return currentUser;
    }

    // check if user is logged in
    public boolean isLogged() {
        return currentUser != null;
    }
}
