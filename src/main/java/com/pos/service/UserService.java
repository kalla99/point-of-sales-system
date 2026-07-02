package com.pos.service;

import com.pos.entity.User;
import com.pos.repository.UserRepository;

public class UserService {
    private UserRepository repo = new UserRepository();
    public void register(User u) {
        try {
            if(u.getUsername().isEmpty()) throw new Exception("Username wajib diisi!");
            repo.addUser(u);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}