package com.talentflow.service;

import com.talentflow.entity.RefreshToken;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(String email);
    RefreshToken verifyExpiration(RefreshToken token);
    RefreshToken findByToken(String token);
}
