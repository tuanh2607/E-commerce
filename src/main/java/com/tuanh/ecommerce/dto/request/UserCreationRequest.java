package com.tuanh.ecommerce.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreationRequest {
    @NotNull private String fullname;

    @NotNull private String username;

    @Size(min = 8, max = 15, message = "password must be from 8 to 15 characters")
    private String password;

    @Email(message = "Email is not exist")
    private String email;

    @NotNull private String phone;
}
