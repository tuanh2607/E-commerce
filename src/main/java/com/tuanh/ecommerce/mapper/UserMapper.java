package com.tuanh.ecommerce.mapper;

import com.tuanh.ecommerce.dto.request.UserCreationRequest;
import com.tuanh.ecommerce.dto.response.GetInfoUserResponse;
import com.tuanh.ecommerce.dto.response.UserResponse;
import com.tuanh.ecommerce.entity.user.User;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "cart", ignore = true)
    User fromCreationUserRequestToUser(UserCreationRequest request);

    UserResponse fromUserToUserCreationResponse(User user);

    GetInfoUserResponse fromUserToGetInfoUserResponse(User user);
}
