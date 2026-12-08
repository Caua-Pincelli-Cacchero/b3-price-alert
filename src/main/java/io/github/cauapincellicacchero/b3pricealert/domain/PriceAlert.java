package io.github.cauapincellicacchero.b3pricealert.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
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

    public PriceAlert(UUID id, UUID chatID, BigDecimal targetPrice, String ticker, Direction direction, BigDecimal lastPrice, AlertStatus status, Instant createdAt, Instant triggeredAt, Instant notifiedAt) {
        this.id = id;
        this.chatID = chatID;
        this.targetPrice = targetPrice;
        this.ticker = ticker.toUpperCase();
        this.direction = direction;
        this.lastPrice = lastPrice;
        this.status = status;
        this.createdAt = createdAt;
        this.triggeredAt = triggeredAt;
        this.notifiedAt = notifiedAt;
    }

    public void pauseAlert(PriceAlert alert) {
       alert.setStatus(AlertStatus.PAUSED);
    }

    public UUID getId() {
        return id;
    }

    public UUID getChatID() {
        return chatID;
    }

    public BigDecimal getTargetPrice() {
        return targetPrice;
    }

    public String getTicker() {
        return ticker;
    }

    public Direction getDirection() {
        return direction;
    }

    public AlertStatus getStatus() {
        return status;
    }

    public BigDecimal getLastPrice() {
        return lastPrice;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getTriggeredAt() {
        return triggeredAt;
    }

    public Instant getNotifiedAt() {
        return notifiedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PriceAlert that = (PriceAlert) o;
        return Objects.equals(id, that.id) && Objects.equals(chatID, that.chatID) && Objects.equals(ticker, that.ticker) && Objects.equals(targetPrice, that.targetPrice) && direction == that.direction && status == that.status && Objects.equals(lastPrice, that.lastPrice) && Objects.equals(createdAt, that.createdAt) && Objects.equals(triggeredAt, that.triggeredAt) && Objects.equals(notifiedAt, that.notifiedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, chatID, ticker, targetPrice, direction, status, lastPrice, createdAt, triggeredAt, notifiedAt);
    }

    public void resetAlert(PriceAlert alert) {
        if (alert.status == AlertStatus.TRIGGERED) {
            alert.setStatus(AlertStatus.ACTIVE);
        }
    }

    public void alertTrigged(PriceAlert alert) {
        alert.setStatus(AlertStatus.TRIGGERED);
    }

    public void setStatus(AlertStatus status) {
        this.status = status;
    }
}
