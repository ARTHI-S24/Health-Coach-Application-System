package com.examly.springapp.service;

import com.examly.springapp.dto.*;

public interface AuthService {

    JwtResponse login(LoginRequestDto request);

    ApiResponse register(RegisterRequest request);

    ApiResponse forgotPassword(ForgotPasswordRequest request);

    ApiResponse resetPassword(ResetPasswordRequest request);

    ApiResponse changePassword(String email, ChangePasswordRequest request);
}
