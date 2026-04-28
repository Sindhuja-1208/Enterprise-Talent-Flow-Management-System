package com.talentflow.dto;

import lombok.Data;

@Data
public class UserResponseDTO {
    private String email;
    private String roleName;
    private String message;
    private String phone;
    private String Name;

    // Getters and Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
