package com.abhishek.service;

import com.abhishek.exception.UserException;
import com.abhishek.model.User;

public interface UserService {

    public User findUserById(Long userId) throws UserException;

    public User findUserProfileByJwt(String jwt) throws UserException;
}