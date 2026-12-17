package com.cogniva.order.domain;
import com.cogniva.order.domain.events.*;
import com.cogniva.order.domain.exception.InvalidOrderException;
import com.cogniva.order.domain.line.OrderLine;
import com.cogniva.order.domain.state.OrderState;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
public final class Order {
 private final String id; private final List<OrderLine> lines = new ArrayList<>(); private final List<Object> domainEvents = new ArrayList<>(); private OrderState state = OrderState.DRAFT; private Instant paidAt;
 public Order(String id) { if (id == null || id.isBlank()) throw new IllegalArgumentException("Order id is required"); this.id=id; }
 public void addLine(OrderLine line) { requireState(OrderState.DRAFT, "Only draft orders can be changed"); lines.add(Objects.requireNonNull(line)); }
 public void confirm(Instant now) { requireState(OrderState.DRAFT, "Only draft orders can be confirmed"); if(lines.isEmpty()) throw new InvalidOrderException("An order must contain at least one line before confirmation"); state=OrderState.CONFIRMED; domainEvents.add(new OrderConfirmed(id, Objects.requireNonNull(now))); }
 public void recordPayment(BigDecimal amount, Instant now) { requireState(OrderState.CONFIRMED, "Only confirmed orders can be paid"); Objects.requireNonNull(amount); if(amount.compareTo(total()) != 0) throw new InvalidOrderException("Payment amount must equal order total"); state=OrderState.PAID; paidAt=Objects.requireNonNull(now); domainEvents.add(new PaymentRecorded(id, amount, now)); }
 public void cancel(String reason, Instant now) { if(state==OrderState.PAID || state==OrderState.CANCELLED) throw new InvalidOrderException("Paid or cancelled orders cannot be cancelled"); if(reason==null || reason.isBlank()) throw new InvalidOrderException("Cancellation reason is required"); state=OrderState.CANCELLED; domainEvents.add(new OrderCancelled(id, reason, Objects.requireNonNull(now))); }
 private void requireState(OrderState expected, String message) { if(state!=expected) throw new InvalidOrderException(message); }
 public BigDecimal total() { return lines.stream().map(OrderLine::lineTotal).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2, java.math.RoundingMode.HALF_UP); }
 public String id(){return id;} public OrderState state(){return state;} public List<OrderLine> lines(){return List.copyOf(lines);} public Optional<Instant> paidAt(){return Optional.ofNullable(paidAt);} public List<Object> domainEvents(){return List.copyOf(domainEvents);} public List<Object> pullDomainEvents(){List<Object> copy=List.copyOf(domainEvents); domainEvents.clear(); return copy;}
}
