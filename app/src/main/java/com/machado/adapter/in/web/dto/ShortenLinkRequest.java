package com.machado.adapter.in.web.dto;

import com.machado.core.domain.Link;
import com.machado.core.domain.User;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.UUID;

public record ShortenLinkRequest(
        @NotBlank String uniqueLinkSlug,
        @NotBlank String originalUrl,
        UtmTagsRequest utm,
        LocalDateTime expirationDateTime
) {

    public Link toDomain(UUID userId) {
        return new Link(
                uniqueLinkSlug,
                new User(userId),
                utm.toDomain(),
                originalUrl,
                true,
                expirationDateTime,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}
