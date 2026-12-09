package io.github.cauapincellicacchero.b3pricealert.infra.persistence;

import io.github.cauapincellicacchero.b3pricealert.domain.AlertRepository;
import io.github.cauapincellicacchero.b3pricealert.domain.AlertStatus;
import io.github.cauapincellicacchero.b3pricealert.domain.PriceAlert;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaAlertRepository implements AlertRepository {

    private final PriceAlertMapper mapper;
    private final PriceAlertJpaRepository repository;

    public JpaAlertRepository(PriceAlertJpaRepository repository, PriceAlertMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public PriceAlert saveAlert(PriceAlert alert) {
        PriceAlertEntity alertToEntity = mapper.toEntity(alert);
        PriceAlertEntity savedEntity = null;

        if (alert.getId() == null) {
            savedEntity = repository.save(alertToEntity);
        } else {
            PriceAlertEntity entity = repository.findById(alert.getId()).orElseThrow();
            mapper.applyStateTo(alert, entity);
            savedEntity = repository.save(entity);
        }

        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<PriceAlert> findByChatId(UUID chatId) {
        return repository.findByChatID(chatId).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<PriceAlert> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public void remove(UUID alertId, UUID chatId) {
        repository.findById(alertId)
                .filter(e -> e.getChatID().equals(chatId))
                .ifPresent(repository::delete);
    }

    @Override
    public List<PriceAlert> findAssets() {
        return repository.findByStatus(AlertStatus.ACTIVE).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
