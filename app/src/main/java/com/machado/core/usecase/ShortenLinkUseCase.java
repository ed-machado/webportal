package com.machado.core.usecase;

import com.machado.adapter.in.web.dto.ShortenLinkResponse;
import com.machado.core.domain.Link;
import com.machado.core.exception.UrlAlreadyShortenedException;
import com.machado.core.port.in.ShortenLinkPortIn;
import com.machado.core.port.out.LinkRepositoryPortOut;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ShortenLinkUseCase implements ShortenLinkPortIn {

    private final LinkRepositoryPortOut linkRepositoryPortOut;

    public ShortenLinkUseCase(LinkRepositoryPortOut linkRepositoryPortOut) {
        this.linkRepositoryPortOut = linkRepositoryPortOut;
    }


    @Override
    public ShortenLinkResponse execute(Link link) {


        Optional<Link> shortenedUrl = linkRepositoryPortOut.findById(link.getLinkId());

        if (shortenedUrl.isPresent()) {
            throw new UrlAlreadyShortenedException();
        }

        linkRepositoryPortOut.save(link);

        return new ShortenLinkResponse("http://localhost:3000/" + link.getLinkId());
    }
}
