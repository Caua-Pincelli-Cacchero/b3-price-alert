package io.github.cauapincellicacchero.b3pricealert.domain;

import java.util.UUID;

public interface AlertRepository {

    void saveAlert(PriceAlert alert);
    void findByChatId(UUID chatId);
    void findAssets();
    void findById();
    void removeByChatId(UUID alertId, UUID chatId);

}
