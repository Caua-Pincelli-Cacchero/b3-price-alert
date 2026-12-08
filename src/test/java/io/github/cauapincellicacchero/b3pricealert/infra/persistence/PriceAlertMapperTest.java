package io.github.cauapincellicacchero.b3pricealert.infra.persistence;

import io.github.cauapincellicacchero.b3pricealert.domain.AlertStatus;
import io.github.cauapincellicacchero.b3pricealert.domain.Direction;
import io.github.cauapincellicacchero.b3pricealert.domain.PriceAlert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PriceAlertMapperTest {

    private final PriceAlertMapper mapper = new PriceAlertMapper();
    private final UUID uuid = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
    PriceAlertEntity entity = new PriceAlertEntity();
    PriceAlert alert = new PriceAlert(
            uuid,
            uuid,
            BigDecimal.valueOf(40.5),
            "petr4",
            Direction.ABOVE,
            BigDecimal.valueOf(45.0),
            AlertStatus.ACTIVE,
            Instant.parse("2024-03-15T13:45:30Z"),
            Instant.parse("2024-03-15T14:10:00Z"),
            Instant.parse("2024-03-15T14:10:07Z")
    );

    @Test
    void convertEntityToDomain() {
        entity.setId(uuid);
        entity.setChatID(uuid);
        entity.setTargetPrice(BigDecimal.valueOf(40.5));
        entity.setTicker("petr4");
        entity.setDirection(Direction.ABOVE);
        entity.setLastPrice(BigDecimal.valueOf(45.0));
        entity.setStatus(AlertStatus.ACTIVE);
        entity.setCreatedAt(Instant.parse("2024-03-15T13:45:30Z"));
        entity.setTriggeredAt(Instant.parse("2024-03-15T14:10:00Z"));
        entity.setNotifiedAt(Instant.parse("2024-03-15T14:10:07Z"));

        PriceAlert mapperToDomain = mapper.toDomain(entity);
        Assertions.assertEquals(alert, mapperToDomain);
    }

    @Test
    void convertDomainToEntity() {
        entity.setId(uuid);
        entity.setChatID(uuid);
        entity.setTargetPrice(BigDecimal.valueOf(40.5));
        entity.setTicker("PETR4");
        entity.setDirection(Direction.ABOVE);
        entity.setLastPrice(BigDecimal.valueOf(45.0));
        entity.setStatus(AlertStatus.ACTIVE);
        entity.setCreatedAt(Instant.parse("2024-03-15T13:45:30Z"));
        entity.setTriggeredAt(Instant.parse("2024-03-15T14:10:00Z"));
        entity.setNotifiedAt(Instant.parse("2024-03-15T14:10:07Z"));
        PriceAlertEntity mapperToEntity = mapper.toEntity(alert);
        Assertions.assertEquals(entity, mapperToEntity);
    }
}
