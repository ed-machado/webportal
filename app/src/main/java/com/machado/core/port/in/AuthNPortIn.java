package com.machado.core.port.in;

import com.machado.adapter.in.web.dto.LoginRequest;
import com.machado.adapter.in.web.dto.LoginResponse;

public interface AuthNPortIn {

    LoginResponse execute(LoginRequest loginRequest);
}
