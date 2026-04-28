package com.talentflow.dto;

public class LoginResponseDTO {
    private String accessToken;
    private String message;
    private String refreshToken;




    public LoginResponseDTO(String accessToken,String message,String refreshToken){
        this.accessToken=accessToken;
        this.message=message;
        this.refreshToken=refreshToken;
    }
    public LoginResponseDTO(){

    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
