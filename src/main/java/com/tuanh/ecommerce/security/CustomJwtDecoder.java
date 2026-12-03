package com.tuanh.ecommerce.security;

import com.tuanh.ecommerce.enums.ErrorCode;
import com.tuanh.ecommerce.exception.AppException;
import com.tuanh.ecommerce.repository.InvalidatedTokenRepository;

import lombok.RequiredArgsConstructor;

import org.jspecify.annotations.NonNull;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class CustomJwtDecoder implements JwtDecoder {
    private final JwtDecoder nimbusJwtDecoder;
    private final InvalidatedTokenRepository invalidatedTokenRepository;

    @Override
    @NonNull
    public Jwt decode(@NonNull String token) throws JwtException {
        Jwt jwt = nimbusJwtDecoder.decode(token);
        Instant expiredAt = jwt.getExpiresAt();
        if (expiredAt != null && expiredAt.isBefore(Instant.now())
                || invalidatedTokenRepository.existsById(jwt.getId())) {
            throw new AppException(ErrorCode.ERROR_TOKEN);
        }
        return jwt;
    }
}
