package com.cogniva.order.domain.events;
import java.math.BigDecimal;
import java.time.Instant;
public record PaymentRecorded(String orderId, BigDecimal amount, Instant occurredAt) {}
