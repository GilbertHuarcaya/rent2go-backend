package com.rent2go.iam.interfaces.rest.transform;

import com.rent2go.iam.domain.model.commands.LoginCommand;
import com.rent2go.iam.interfaces.rest.resources.LoginResource;
import org.springframework.stereotype.Component;

@Component
public class LoginCommandFromResourceAssembler {
    public LoginCommand toCommandFromResource(LoginResource resource) {
        return new LoginCommand(
                resource.email(),
                resource.password()
        );
    }
}
