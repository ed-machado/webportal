package com.machado.adapter.out.persistance;

import com.machado.adapter.out.persistance.entity.LinkAnalyticsEntity;
import com.machado.core.domain.Link;
import com.machado.core.port.out.AnalyticsRepositoryPortOut;
import io.awspring.cloud.dynamodb.DynamoDbTemplate;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.enhanced.dynamodb.Key;

import java.time.Instant;
import java.time.LocalDate;

@Component
public class AnalyticsDynamoDbAdapterOut implements AnalyticsRepositoryPortOut {

    private final DynamoDbTemplate dynamoDbTemplate;

    public AnalyticsDynamoDbAdapterOut(DynamoDbTemplate dynamoDbTemplate) {
        this.dynamoDbTemplate = dynamoDbTemplate;

    }

    @Override
    public void updateClickCount(Link link) {

        var date = LocalDate.now();

        var key = Key.builder()
                .partitionValue(link.getLinkId())
                .sortValue(date.toString())
                .build();

        var entity = dynamoDbTemplate.load(key, LinkAnalyticsEntity.class);

        if (entity != null) {
            entity.setUpdatedAt(Instant.now());
            dynamoDbTemplate.update(entity);
        } else {
            dynamoDbTemplate.save(LinkAnalyticsEntity.fromDomain(link, date));
        }
    }
}
