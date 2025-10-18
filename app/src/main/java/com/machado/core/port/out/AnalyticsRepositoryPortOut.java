package com.machado.core.port.out;

import com.machado.core.domain.Link;

public interface AnalyticsRepositoryPortOut {

    void updateClickCount(Link link);
}
