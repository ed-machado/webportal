package com.machado.core.usecase;

import com.machado.adapter.in.web.dto.LoginRequest;
import com.machado.adapter.in.web.dto.LoginResponse;
import com.machado.core.exception.UserNotFoundException;
import com.machado.core.port.in.AuthNPortIn;
import com.machado.core.port.out.UserRepositoryPortOut;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class AuthNUseCase implements AuthNPortIn {

    private final JwtEncoder jwtEncoder;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepositoryPortOut userRepositoryPortOut;

    public AuthNUseCase(JwtEncoder jwtEncoder, BCryptPasswordEncoder bCryptPasswordEncoder, UserRepositoryPortOut userRepositoryPortOut) {
        this.jwtEncoder = jwtEncoder;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepositoryPortOut = userRepositoryPortOut;
    }

    @Override
    public LoginResponse execute(LoginRequest loginRequest) {

        var userOpt = userRepositoryPortOut.findByEmail(loginRequest.email())
                .orElseThrow(UserNotFoundException::new);

        System.out.println("Login request pass: " + loginRequest.password());
        System.out.println("userOpt pass: " + userOpt.getPassword());
        var isPasswordValid = bCryptPasswordEncoder.matches(loginRequest.password(), userOpt.getPassword());

        if (!isPasswordValid) {
            throw new UserNotFoundException();
        }

        var expiresIn = 9000L;
        var claims = JwtClaimsSet.builder()
                .subject(userOpt.getUserId().toString())
                .issuer("webportal")
                .claim("email", userOpt.getEmail())
                .expiresAt(Instant.now().plusSeconds(expiresIn))
                .build();

        var tokenJwt = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        System.out.printf("JWT generated: %s", tokenJwt);

        return new LoginResponse(tokenJwt, expiresIn);
    }
}
