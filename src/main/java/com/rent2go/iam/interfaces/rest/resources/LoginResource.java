package com.rent2go.iam.interfaces.rest.resources;

public record LoginResource(
        String email,
        String password
) {
}
