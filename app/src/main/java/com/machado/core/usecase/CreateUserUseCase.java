package com.machado.core.usecase;

import com.machado.core.domain.User;
import com.machado.core.exception.UserAlreadyExistException;
import com.machado.core.port.in.CreateUserPortIn;
import com.machado.core.port.out.UserRepositoryPortOut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CreateUserUseCase implements CreateUserPortIn {

    private static final Logger LOG = LoggerFactory.getLogger(CreateUserUseCase.class);

    private final UserRepositoryPortOut userRepositoryPortOut;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public CreateUserUseCase(UserRepositoryPortOut userRepositoryPortOut, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepositoryPortOut = userRepositoryPortOut;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public User execute(User user) {

        var optUser = userRepositoryPortOut.findByEmail(user.getEmail());
        if (optUser.isPresent()) {
            throw new UserAlreadyExistException();
        }

        user.encodePassword(bCryptPasswordEncoder);

        LOG.info("UserControllerAdapterIn execute: {}", user.getEmail());
        var userCreated = userRepositoryPortOut.save(user);

        LOG.info("User created successfully: {}", user.getUserId());
        return userCreated;
    }
}
