package com.machado.core.port.in;

import com.machado.adapter.in.web.dto.ShortenLinkResponse;
import com.machado.core.domain.Link;

public interface ShortenLinkPortIn {

    ShortenLinkResponse execute(Link link);
}
