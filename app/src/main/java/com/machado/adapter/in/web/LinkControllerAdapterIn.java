package com.machado.adapter.in.web;

import com.machado.adapter.in.web.dto.ShortenLinkRequest;
import com.machado.adapter.in.web.dto.ShortenLinkResponse;
import com.machado.core.port.in.RedirectPortIn;
import com.machado.core.port.in.ShortenLinkPortIn;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
public class LinkControllerAdapterIn {

    private final ShortenLinkPortIn shortenLinkPortIn;
    private final RedirectPortIn redirectPortIn;

    public LinkControllerAdapterIn(ShortenLinkPortIn shortenLinkPortIn,
                                   RedirectPortIn redirectPortIn) {
        this.shortenLinkPortIn = shortenLinkPortIn;
        this.redirectPortIn = redirectPortIn;
    }

    @PostMapping("/links")
    public ResponseEntity<ShortenLinkResponse> shortenLink(@RequestBody @Valid ShortenLinkRequest req,
                                                           JwtAuthenticationToken token) {

        var userId = UUID.fromString(token.getToken().getSubject());
        var res = shortenLinkPortIn.execute(req.toDomain(userId));

        return ResponseEntity.created(URI.create("/links")).body(res);
    }

    @GetMapping("/{linkId}")
    public ResponseEntity<String> redirect(@PathVariable(name = "linkId") String linkId) {

        var fullUrl = redirectPortIn.execute(linkId);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(fullUrl));

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}
