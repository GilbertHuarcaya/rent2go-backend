package com.rent2go.iam.interfaces.rest.transform;

import com.rent2go.iam.domain.model.commands.RegisterUserCommand;
import com.rent2go.iam.interfaces.rest.resources.RegisterUserResource;
import org.springframework.stereotype.Component;

@Component
public class RegisterUserCommandFromResourceAssembler {
    public RegisterUserCommand toCommandFromResource(RegisterUserResource resource) {
        return new RegisterUserCommand(
                resource.email(),
                resource.password(),
                resource.username()
        );
    }
}
