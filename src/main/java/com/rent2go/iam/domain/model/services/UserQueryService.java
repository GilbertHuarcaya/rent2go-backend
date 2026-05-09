package com.rent2go.iam.domain.model.services;

import com.rent2go.iam.domain.model.aggregates.User;
import com.rent2go.iam.domain.model.queries.GetUserByEmailQuery;
import com.rent2go.iam.domain.model.queries.GetUserByIdQuery;
import com.rent2go.iam.domain.model.queries.ValidateTokenQuery;
import java.util.Optional;

public interface UserQueryService {
    Optional<User> handle(GetUserByEmailQuery query);
    Optional<User> handle(GetUserByIdQuery query);
    Long handle(ValidateTokenQuery query);
}
