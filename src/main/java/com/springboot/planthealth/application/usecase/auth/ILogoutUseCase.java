package com.springboot.planthealth.application.usecase.auth;

import java.util.UUID;

public interface ILogoutUseCase {
    void execute(UUID userId);
}
