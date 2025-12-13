package com.khalid.service;

import com.khalid.request.LoginRequest;
import com.khalid.response.AuthResponse;
import com.khalid.response.SignupRequest;

public interface AuthService {
    void sentLoginOtp(String email) throws Exception;
    String createUser(SignupRequest request) throws Exception;
    AuthResponse signing(LoginRequest req);
}
