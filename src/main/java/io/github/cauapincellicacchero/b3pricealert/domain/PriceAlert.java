package io.github.cauapincellicacchero.b3pricealert.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PriceAlert {

    UUID id;
    UUID chatID;
    String ticker;
    BigDecimal targetPrice;
    Direction direction;
    AlertStatus status;
    BigDecimal lastPrice;
    Instant createdAt;
    Instant triggeredAt;
    Instant notifiedAt;

    public PriceAlert(String ticker, UUID chatID, BigDecimal targetPrice, AlertStatus status, Instant createdAt) {
        this.ticker = ticker.toUpperCase();
        this.chatID = chatID;
        this.targetPrice = targetPrice;
        this.status = status;
        this.createdAt = createdAt;
    }

    private void pauseAlert(PriceAlert alert) {
       alert.setStatus(AlertStatus.PAUSED);
    }

    private void resetAlert(PriceAlert alert) {
        if (alert.status != AlertStatus.PAUSED) {
            alert.setStatus(AlertStatus.ACTIVE);
        }
    }

    private void alertTrigged(PriceAlert alert) {
        alert.setStatus(AlertStatus.TRIGGERED);
    }

    public void setStatus(AlertStatus status) {
        this.status = status;
    }
}
