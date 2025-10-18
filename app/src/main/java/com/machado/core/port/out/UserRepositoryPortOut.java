package com.machado.core.port.out;

import com.machado.core.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepositoryPortOut {

    User save(User user);

    Optional<User> findByEmail(String email);

    void deleteById(UUID userId);

    Optional<User> findById(UUID userId);
}
