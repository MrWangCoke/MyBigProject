package org.example.managejava.controller; // 1. 补上包名

import org.springframework.beans.factory.annotation.Autowired; // 2. 补上所有导包
import org.springframework.web.bind.annotation.*;
import org.example.managejava.entity.User;
import org.example.managejava.service.UserService;
import org.example.managejava.common.Result;
import org.example.managejava.dto.LoginDto;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDto loginDto) {
        System.out.println("-----【调试日志】后端收到的数据：用户名=" + loginDto.getUsername() + ", 密码=" + loginDto.getPassword() + ", 身份=" + loginDto.getRole());;
        User user = userService.getByUsername(loginDto.getUsername());

        if (user == null || !user.getPassword().equals(loginDto.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        if (!user.getRole().equals(loginDto.getRole())) {
            return Result.error("角色选择错误");
        }

        // 返回 Token 和用户信息
        String token = "fake-token-" + user.getId();
        return Result.success(Map.of("token", token, "name", user.getName(), "role", user.getRole()));
    }
}