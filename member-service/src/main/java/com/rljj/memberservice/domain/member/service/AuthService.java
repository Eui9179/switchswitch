package com.rljj.memberservice.domain.member.service;

import com.rljj.memberservice.domain.member.controller.dto.SignupRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {

    void signup(SignupRequest signupRequest);

    String refreshAuthorization(String accessToken, HttpServletResponse response);

    void updateRefreshToken(Long memberId, String refreshToken);
}
