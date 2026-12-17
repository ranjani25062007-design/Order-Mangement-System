package com.cogniva.order.domain.line;
import java.math.BigDecimal;
import java.util.Objects;
public record OrderLine(String productId, int quantity, BigDecimal unitPrice) {
 public OrderLine { if (productId == null || productId.isBlank()) throw new IllegalArgumentException("Product id is required"); if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive"); Objects.requireNonNull(unitPrice, "Unit price is required"); if (unitPrice.signum() < 0) throw new IllegalArgumentException("Unit price cannot be negative"); unitPrice = unitPrice.setScale(2, java.math.RoundingMode.HALF_UP); }
 public BigDecimal lineTotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
}
