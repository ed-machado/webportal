package com.machado.adapter.in.web;

import com.machado.adapter.in.web.dto.LoginRequest;
import com.machado.adapter.in.web.dto.LoginResponse;
import com.machado.core.usecase.AuthNUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenControllerAdapterIn {

    private final AuthNUseCase authNUseCase;

    public TokenControllerAdapterIn(AuthNUseCase authNUseCase) {
        this.authNUseCase = authNUseCase;
    }

    @PostMapping("/oauth/token")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        var res = authNUseCase.execute(loginRequest);
        return ResponseEntity.ok(res);
    }
}
