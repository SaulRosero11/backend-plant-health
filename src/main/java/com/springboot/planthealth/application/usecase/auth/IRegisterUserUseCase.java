package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.presentation.dto.response.RegisterResponse;

public interface IRegisterUserUseCase {
    RegisterResponse execute(String fullName, String email, String password);
}
