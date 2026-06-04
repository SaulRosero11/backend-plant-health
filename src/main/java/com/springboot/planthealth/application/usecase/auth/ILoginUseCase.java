package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.presentation.dto.response.AuthResponse;

public interface ILoginUseCase {
    AuthResponse execute(String email, String password);
}
