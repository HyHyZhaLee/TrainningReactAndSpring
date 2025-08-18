package com.learnJSB3.identity_service.mapper;

import com.learnJSB3.identity_service.dto.request.UserCreationRequest;
import com.learnJSB3.identity_service.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
}
