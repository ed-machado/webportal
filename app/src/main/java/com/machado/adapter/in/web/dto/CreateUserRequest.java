package com.machado.adapter.in.web.dto;

import com.machado.core.domain.User;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record CreateUserRequest(@NotBlank @Length(min = 3, max = 50) String email,
                                @NotBlank @Length(min = 8) String password,
                                @NotBlank @Length(min = 3, max = 50) String nickname) {

    public User toDomain() {
        return new User(this.email, this.password, this.nickname);
    }
}
