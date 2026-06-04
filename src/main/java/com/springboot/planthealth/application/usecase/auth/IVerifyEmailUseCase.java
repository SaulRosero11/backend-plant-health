package com.springboot.planthealth.application.usecase.auth;

import com.springboot.planthealth.presentation.dto.response.VerifyEmailResponse;

public interface IVerifyEmailUseCase {
    VerifyEmailResponse execute(String token);
}
