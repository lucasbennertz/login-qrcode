package com.ltech.login.service;

import com.ltech.login.model.UserModel;
import com.ltech.login.repositorie.UserRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepositorie repositorie;

    public List<UserModel> getAllUsers() {
        return repositorie.findAll();
    }
}
