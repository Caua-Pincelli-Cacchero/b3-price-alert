package io.github.cauapincellicacchero.b3pricealert.infra.persistence;

import io.github.cauapincellicacchero.b3pricealert.domain.AlertStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PriceAlertJpaRepository extends JpaRepository<PriceAlertEntity, UUID> {
    List<PriceAlertEntity> findByChatID(UUID chatId);

    List<PriceAlertEntity> findByStatus(AlertStatus alertStatus);

}
