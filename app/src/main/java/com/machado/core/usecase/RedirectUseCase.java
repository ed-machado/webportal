package com.machado.core.usecase;

import com.machado.core.exception.LinkNotFoundException;
import com.machado.core.port.in.RedirectPortIn;
import com.machado.core.port.out.AnalyticsRepositoryPortOut;
import com.machado.core.port.out.LinkRepositoryPortOut;
import org.springframework.stereotype.Component;

@Component
public class RedirectUseCase implements RedirectPortIn {

    private final LinkRepositoryPortOut linkRepositoryPortOut;
    private final AnalyticsRepositoryPortOut analyticsRepositoryPortOut;

    public RedirectUseCase(LinkRepositoryPortOut linkRepositoryPortOut,
                           AnalyticsRepositoryPortOut analyticsRepositoryPortOut) {
        this.linkRepositoryPortOut = linkRepositoryPortOut;
        this.analyticsRepositoryPortOut = analyticsRepositoryPortOut;
    }

    @Override
    public String execute(String linkId) {

        var link = linkRepositoryPortOut.findById(linkId)
                .orElseThrow(LinkNotFoundException::new);

        analyticsRepositoryPortOut.updateClickCount(link);

        return link.generateFullUrl();
    }
}
