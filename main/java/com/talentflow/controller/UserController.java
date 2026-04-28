package com.talentflow.controller;
import com.talentflow.dto.*;
import com.talentflow.entity.RefreshToken;
import com.talentflow.entity.User;
import com.talentflow.security.JwtService;
import com.talentflow.service.RefreshTokenService;
import com.talentflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.Map;



import com.talentflow.dto.*;
import com.talentflow.entity.RefreshToken;
import com.talentflow.entity.User;
import com.talentflow.security.JwtService;
import com.talentflow.service.RefreshTokenService;
import com.talentflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    // ✅ ONLY ONE CONSTRUCTOR
    public UserController(UserService userService,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService,
                          RefreshTokenService refreshTokenService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    // ---------------- REGISTER ----------------
    @PostMapping("/register")
    public UserResponseDTO registerUser(@Valid @RequestBody UserRegisterDTO dto) {
        return userService.registerUser(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority()
                .replace("ROLE_", "");

        String accessToken = jwtService.generateToken(
                userDetails.getUsername(),
                role
        );

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(userDetails.getUsername());

        LoginResponseDTO response = new LoginResponseDTO();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken.getToken());
        response.setMessage("Login Successful");

        return ResponseEntity.ok(response);
    }


    // ---------------- REFRESH ----------------
    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refreshToken(
            @RequestBody Map<String, String> request) {

        String requestToken = request.get("refreshToken");

        RefreshToken refreshToken =
                refreshTokenService.findByToken(requestToken);

        refreshTokenService.verifyExpiration(refreshToken);

        User user = refreshToken.getUser();

        String newAccessToken = jwtService.generateToken(
                user.getEmail(),
                user.getRole().getRoleName()
        );

        LoginResponseDTO response = new LoginResponseDTO();
        response.setAccessToken(newAccessToken);
        response.setMessage("Token Refreshed Successfully");
        response.setRefreshToken(requestToken);

        return ResponseEntity.ok(response);
    }

    // 🔥 ONLY USER CAN ACCESS
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/profile")
    public UserResponseDTO profile(Authentication authentication) {
        String email = authentication.getName();
        return userService.getProfile(email);
    }

    @GetMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers() {
        return ResponseEntity.ok(
                new ApiResponse<>("Users fetched succesfully",
                        userService.getAllUsers())
        );
    }

    @PutMapping("/user/update")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<User>> updateProfile(
            Authentication authentication,
            @RequestBody User updatedUser) {

        String email = authentication.getName();
        User user = userService.updateProfile(email, updatedUser);

        return ResponseEntity.ok(
                new ApiResponse<>("profile updated successfully", user)
        );
    }

    @DeleteMapping("/admin/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                new ApiResponse<>("user deleeted successfully", null)
        );
    }
}