package com.tuanh.ecommerce.security;

import org.springframework.security.oauth2.jwt.BadJwtException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Component;

import com.tuanh.ecommerce.enums.ErrorCode;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CustomJwtDecoder implements JwtDecoder{
    private final JwtDecoder nimbusJwtDecoder;

    @Override
    public Jwt decode(String token) throws JwtException{
        try {
            return nimbusJwtDecoder.decode(token);
        } catch (BadJwtException e) {
            throw new JwtException(ErrorCode.INVALID_BARER_TOKEN.getMessage(), e);
        }
    }
}
