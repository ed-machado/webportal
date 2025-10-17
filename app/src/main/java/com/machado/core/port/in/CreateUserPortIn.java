package com.machado.core.port.in;

import com.machado.core.domain.User;

public interface CreateUserPortIn {

    User execute(User createUserRequest);
}
