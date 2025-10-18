package com.machado.core.domain;

import io.micrometer.common.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;

import static com.machado.config.Constants.*;

public class Link {

    private String linkId;
    private String originalUrl;
    private UtmTags utmTags;
    private User user;
    private Boolean active;
    private LocalDateTime expirationDateTime;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;

    public Link(String linkId,
                User user,
                UtmTags utmTags,
                String originalUrl,
                Boolean active,
                LocalDateTime expirationDateTime,
                LocalDateTime updatedAt,
                LocalDateTime createdAt) {
        this.linkId = linkId;
        this.originalUrl = originalUrl;
        this.utmTags = utmTags;
        this.user = user;
        this.active = active;
        this.expirationDateTime = expirationDateTime;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getLinkId() {
        return linkId;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public UtmTags getUtmTags() {
        return utmTags;
    }

    public User getUser() {
        return user;
    }

    public Boolean getActive() {
        return active;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getExpirationDateTime() {
        return expirationDateTime;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String generateFullUrl() {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(originalUrl);

        if (StringUtils.isNotBlank(utmTags.getUtmCampaign())) {
            builder.queryParam(UTM_CAMPAIGN, utmTags.getUtmCampaign());
        }
        if (StringUtils.isNotBlank(utmTags.getUtmCampaign())) {
            builder.queryParam(UTM_MEDIUM, utmTags.getUtmMedium());
        }
        if (StringUtils.isNotBlank(utmTags.getUtmCampaign())) {
            builder.queryParam(UTM_CONTENT, utmTags.getUtmContent());
        }
        if (StringUtils.isNotBlank(utmTags.getUtmCampaign())) {
            builder.queryParam(UTM_SOURCE, utmTags.getUtmSource());
        }

        return builder.toUriString();
    }
}
