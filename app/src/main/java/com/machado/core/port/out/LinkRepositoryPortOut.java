package com.machado.core.port.out;

import com.machado.core.domain.Link;

import java.util.Optional;

public interface LinkRepositoryPortOut {

    Link save(Link link);

    Optional<Link> findById(String linkId);
}
