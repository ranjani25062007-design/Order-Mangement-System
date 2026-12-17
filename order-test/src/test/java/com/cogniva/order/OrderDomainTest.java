package com.cogniva.order;
import com.cogniva.order.domain.*; import com.cogniva.order.domain.exception.*; import com.cogniva.order.domain.line.*; import com.cogniva.order.domain.state.*; import com.cogniva.order.domain.events.*; import org.junit.jupiter.api.Test; import java.math.*; import java.time.*; import static org.junit.jupiter.api.Assertions.*;
class OrderDomainTest { private final Instant now=Instant.parse("2026-01-01T00:00:00Z"); private Order draft(){Order o=new Order("O-1");o.addLine(new OrderLine("P-1",2,new BigDecimal("10.00")));return o;}
 @Test void confirmsNonEmptyOrderAndRaisesEvent(){Order o=draft();o.confirm(now);assertEquals(OrderState.CONFIRMED,o.state());assertEquals(new BigDecimal("20.00"),o.total());assertInstanceOf(OrderConfirmed.class,o.domainEvents().get(0));}
 @Test void cannotConfirmEmptyOrder(){assertThrows(InvalidOrderException.class,()->new Order("O-2").confirm(now));}
 @Test void rejectsNonPositiveQuantity(){assertThrows(IllegalArgumentException.class,()->new OrderLine("P",0,new BigDecimal("2")));}
 @Test void paymentRaisesEventAndMarksPaid(){Order o=draft();o.confirm(now);o.recordPayment(new BigDecimal("20.00"),now);assertEquals(OrderState.PAID,o.state());assertInstanceOf(PaymentRecorded.class,o.domainEvents().get(1));}
 @Test void cancelledOrderCannotBePaid(){Order o=draft();o.confirm(now);o.cancel("customer request",now);assertThrows(InvalidOrderException.class,()->o.recordPayment(new BigDecimal("20.00"),now));}
 @Test void paidOrderCannotBeCancelledOrChanged(){Order o=draft();o.confirm(now);o.recordPayment(new BigDecimal("20.00"),now);assertThrows(InvalidOrderException.class,()->o.cancel("x",now));assertThrows(InvalidOrderException.class,()->o.addLine(new OrderLine("P2",1,new BigDecimal("1"))));}
 @Test void lineListIsImmutable(){Order o=draft();assertThrows(UnsupportedOperationException.class,()->o.lines().clear());}
}
