package io.github.cauapincellicacchero.b3pricealert.infra.persistence;

import io.github.cauapincellicacchero.b3pricealert.domain.AlertStatus;
import io.github.cauapincellicacchero.b3pricealert.domain.Direction;
import io.github.cauapincellicacchero.b3pricealert.domain.PriceAlert;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "price_alerts",
        uniqueConstraints = @UniqueConstraint(name = "uk_price_alerts_chat_ticker_direction",
        columnNames = {"chat_id", "ticker", "direction"}
        )
    )
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PriceAlertEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    @Column(name = "chat_id")
    UUID chatID;
    @Version
    long version;
    String ticker;
    @Column(name = "target_price")
    BigDecimal targetPrice;
    @Enumerated(EnumType.STRING)
    Direction direction;
    @Enumerated(EnumType.STRING)
    AlertStatus status;
    @Column(name = "last_price")
    BigDecimal lastPrice;
    @Column(name = "created_at")
    @CreationTimestamp
    Instant createdAt;
    @Column(name = "triggered_at")
    Instant triggeredAt;
    @Column(name = "notified_at")
    Instant notifiedAt;



    }
