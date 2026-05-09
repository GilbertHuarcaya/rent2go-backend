package com.rent2go.iam.interfaces.rest.transform;

import com.rent2go.iam.domain.model.aggregates.User;
import com.rent2go.iam.interfaces.rest.resources.AuthTokenResource;
import org.springframework.stereotype.Component;

@Component
public class AuthTokenResourceFromUserAssembler {
    public AuthTokenResource toResourceFromUser(User user, String token) {
        return new AuthTokenResource(
                token,
                user.getId(),
                user.getEmail().getValue(),
                user.getUsername().getValue()
        );
    }
}
