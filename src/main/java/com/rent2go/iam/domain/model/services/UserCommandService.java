package com.rent2go.iam.domain.model.services;

import com.rent2go.iam.domain.model.commands.RegisterUserCommand;
import com.rent2go.iam.domain.model.commands.LoginCommand;
import com.rent2go.iam.domain.model.commands.VerifyEmailCommand;

public interface UserCommandService {
    Long handle(RegisterUserCommand command);
    String handle(LoginCommand command);
    void handle(VerifyEmailCommand command);
}
