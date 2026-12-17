package com.cogniva.order.application.commands;
import java.math.BigDecimal;
public record RecordPayment(String orderId, BigDecimal amount) {}
