package org.example.managejava.service;

import org.example.managejava.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public User getByUsername(String username) {
        // 暂时模拟数据库查询，为了让你代码先不报错
        if ("admin".equals(username)) { // 假设这是管理员
            User user = new User();
            user.setId(1L);
            user.setUsername("admin");
            user.setPassword("123456");
            user.setRole(1); // 1是管理员
            user.setName("夏成龙");
            return user;
        } else if ("student".equals(username)) { // 假设这是学生
            User user = new User();
            user.setId(2L);
            user.setUsername("student");
            user.setPassword("123456");
            user.setRole(0); // 0是学生
            user.setName("张三");
            return user;
        }
        return null;
    }
}