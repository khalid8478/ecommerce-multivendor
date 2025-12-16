package com.khalid.service;

import com.khalid.domain.USER_ROLE;
import com.khalid.request.LoginRequest;
import com.khalid.response.AuthResponse;
import com.khalid.response.SignupRequest;

public interface AuthService {
    void sentLoginOtp(String email, USER_ROLE role) throws Exception;
    String createUser(SignupRequest request) throws Exception;
    AuthResponse signing(LoginRequest req) throws Exception;
}
