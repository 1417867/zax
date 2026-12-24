package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public User getByUsername(String username) {
        return userMapper.getByUsername(username);
    }

    public User loginCheck(String username, String password) {
        User user = getByUsername(username);
        if (user == null) {
            return null;
        }
        boolean match = BCrypt.checkpw(password, user.getPassword());
        if (match) {
            return user;
        }
        return null;
    }
}
