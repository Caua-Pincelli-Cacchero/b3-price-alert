package io.github.cauapincellicacchero.b3pricealert.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AlertRepository {

    PriceAlert saveAlert(PriceAlert alert);
    List<PriceAlert> findByChatId(UUID chatId);
    List<PriceAlert> findAssets();
    Optional<PriceAlert> findById(UUID id);
    void remove(UUID alertId, UUID chatId);

}
