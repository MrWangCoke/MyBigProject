package org.example.managejava.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.managejava.entity.User;
import org.example.managejava.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public User getByUsername(String username) {
        // 从数据库查：select * from sys_user where username = ?
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return userMapper.selectOne(queryWrapper);
    }
}