package com.machado.core.port.out;

import com.machado.core.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositoryPortOut {

    User save(User user);

    Optional<User> findByEmail(String email);
}
