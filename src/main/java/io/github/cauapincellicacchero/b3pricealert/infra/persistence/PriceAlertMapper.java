package io.github.cauapincellicacchero.b3pricealert.infra.persistence;

import io.github.cauapincellicacchero.b3pricealert.domain.PriceAlert;
import org.springframework.stereotype.Component;

@Component
public class PriceAlertMapper {

    public PriceAlert toDomain(PriceAlertEntity entity) {
        return new PriceAlert (
                entity.getId(),
                entity.getChatID(),
                entity.getTargetPrice(),
                entity.getTicker(),
                entity.getDirection(),
                entity.getLastPrice(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getTriggeredAt(),
                entity.getNotifiedAt()
                );
    }

    public PriceAlertEntity toEntity(PriceAlert alert) {
        PriceAlertEntity entity = new PriceAlertEntity();
        entity.setId(alert.getId());
        entity.setChatID(alert.getChatID());
        entity.setTicker(alert.getTicker());
        entity.setTargetPrice(alert.getTargetPrice());
        entity.setDirection(alert.getDirection());
        entity.setStatus(alert.getStatus());
        entity.setLastPrice(alert.getLastPrice());
        entity.setCreatedAt(alert.getCreatedAt());
        entity.setTriggeredAt(alert.getTriggeredAt());
        entity.setNotifiedAt(alert.getNotifiedAt());

        return entity;
    }

    public void applyStateTo(PriceAlert alert, PriceAlertEntity entity) {
        entity.setTargetPrice(alert.getTargetPrice());
        entity.setStatus(alert.getStatus());
        entity.setLastPrice(alert.getLastPrice());
        entity.setTriggeredAt(alert.getTriggeredAt());
        entity.setNotifiedAt(alert.getNotifiedAt());

    }
}
