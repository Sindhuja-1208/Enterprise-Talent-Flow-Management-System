package com.talentflow.service;

import com.talentflow.dto.LoginRequestDTO;
import com.talentflow.dto.LoginResponseDTO;
import com.talentflow.dto.UserRegisterDTO;
import com.talentflow.dto.UserResponseDTO;
import com.talentflow.entity.User;

import java.util.List;

public interface UserService {
    UserResponseDTO registerUser(UserRegisterDTO dto);
    LoginResponseDTO login(LoginRequestDTO dto);
    UserResponseDTO getProfile(String email);
    public List<User> getAllUsers();
    public User updateProfile(String email,User updatedUser);
    public void deleteUser(Long id);
    public User findByEmail(String email);




}
