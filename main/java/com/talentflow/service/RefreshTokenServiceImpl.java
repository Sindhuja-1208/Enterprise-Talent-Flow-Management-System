package com.talentflow.service;


import com.talentflow.entity.RefreshToken;
import com.talentflow.entity.User;
import com.talentflow.exception.ResourceNotFoundException;
import com.talentflow.repository.RefreshTokenRepository;
import com.talentflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    private final long refreshTokenDurationMs=7*24*60*60*1000;

    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository,UserRepository userRepository){
        this.refreshTokenRepository=refreshTokenRepository;
        this.userRepository=userRepository;
    }
    @Transactional
    @Override
    public RefreshToken createRefreshToken(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        RefreshToken refreshToken = refreshTokenRepository.findByUser(user)
                .orElse(new RefreshToken());

        refreshToken.setUser(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(
                Instant.now().plusMillis(refreshTokenDurationMs)
        );

        return refreshTokenRepository.save(refreshToken);
    }

@Override
    public RefreshToken verifyExpiration(RefreshToken token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepository.delete(token);
            throw new RuntimeException("refresh token expired please login again");

        }
        return token;
    }

    @Override
    public RefreshToken findByToken(String token){
        return refreshTokenRepository.findByToken(token).orElseThrow(()-> new RuntimeException("refresh token not found"));
    }



}
