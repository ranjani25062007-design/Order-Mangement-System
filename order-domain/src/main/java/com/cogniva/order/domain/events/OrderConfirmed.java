package com.cogniva.order.domain.events;
import java.time.Instant;
public record OrderConfirmed(String orderId, Instant occurredAt) {}
