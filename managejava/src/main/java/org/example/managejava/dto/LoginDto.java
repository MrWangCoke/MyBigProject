package org.example.managejava.dto;

public class LoginDto {
    private String username;
    private String password;
    private Integer role;

    // --- 必须要有下面这些代码，缺一不可 ---

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getRole() {
        return role;
    }

    public void setRole(Integer role) {
        this.role = role;
    }
}