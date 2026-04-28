package com.talentflow.service;

import com.talentflow.dto.LoginRequestDTO;
import com.talentflow.dto.LoginResponseDTO;
import com.talentflow.dto.UserRegisterDTO;
import com.talentflow.dto.UserResponseDTO;
import com.talentflow.entity.Role;
import com.talentflow.entity.User;
import com.talentflow.exception.EmailAlreadyExistsException;
import com.talentflow.exception.ResourceNotFoundException;
import com.talentflow.repository.RefreshTokenRepository;
import com.talentflow.repository.RoleRepository;
import com.talentflow.repository.SkillRepository;
import com.talentflow.repository.UserRepository;
import com.talentflow.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SkillRepository skillRepository;


    @Autowired
    private JwtService jwtService;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;



    @Override
    public UserResponseDTO registerUser(UserRegisterDTO dto) {

        // Duplicate email check
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Email already registered");
        }

        // Role check
        Role role = roleRepository.findByRoleName(dto.getRoleName())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + dto.getRoleName()));

        // Create user
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(role);
        user.setActive(true);
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());

        userRepository.save(user);

        // Response
        UserResponseDTO response = new UserResponseDTO();
        response.setEmail(user.getEmail());
        response.setRoleName(role.getRoleName());
        response.setMessage("User registered successfully");
        response.setName(user.getName());
        response.setPhone(user.getPhone());

        return response;


    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO dto) {
       User user=userRepository.findByEmail(dto.getEmail()).orElseThrow(() ->new ResourceNotFoundException("User not found"));

       if(!passwordEncoder.matches(dto.getPassword(),user.getPassword())){
           throw new RuntimeException("InvalidCredentials");
       }
       String token= jwtService.generateToken(user.getEmail(),user.getRole().getRoleName());
       LoginResponseDTO response=new LoginResponseDTO();
       response.setAccessToken(token);
       response.setMessage("Login successfull");
       return response;
    }

    public UserResponseDTO getProfile(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserResponseDTO dto = new UserResponseDTO();
        dto.setEmail(user.getEmail());
        dto.setRoleName(user.getRole().getRoleName());
        dto.setMessage("Profile fetched successfully");
        dto.setPhone(user.getPhone());
        dto.setName(user.getName());
        dto.setMessage("profile fetched successfully");

        return dto;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateProfile(String email, User updatedUser) {
        User existingUser= userRepository.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("user not found"));
        existingUser.setName(updatedUser.getName());
        existingUser.setPhone(updatedUser.getPhone());
        return userRepository.save(existingUser);
    }



    @Transactional
    @Override
    public void deleteUser(Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // delete refresh token first
        refreshTokenRepository.deleteByUser(user);
        skillRepository.deleteByUser(user);




        // delete user
        userRepository.delete(user);
    }
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("user not found"));
    }


}
