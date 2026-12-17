package com.cogniva.order.domain.events;
import java.time.Instant;
public record OrderCancelled(String orderId, String reason, Instant occurredAt) {}
