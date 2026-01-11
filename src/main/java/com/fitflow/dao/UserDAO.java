package com.fitflow.dao;

import com.fitflow.model.User;
import com.fitflow.exception.FitFlowException;

public interface UserDAO {
    void register(User user) throws FitFlowException;
    User login(String username, String password) throws FitFlowException;
    boolean isUsernameTaken(String username) throws FitFlowException;
}