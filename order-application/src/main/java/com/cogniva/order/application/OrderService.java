package com.cogniva.order.application;
import com.cogniva.order.application.commands.*; import com.cogniva.order.application.ports.*; import com.cogniva.order.domain.Order; import com.cogniva.order.domain.exception.InvalidOrderException;
public class OrderService { private final OrderRepository repository; private final NotificationPort notifications; private final TimeProvider clock;
 public OrderService(OrderRepository repository, NotificationPort notifications, TimeProvider clock){this.repository=repository;this.notifications=notifications;this.clock=clock;}
 public void confirm(ConfirmOrder command){Order order=load(command.orderId()); order.confirm(clock.now()); repository.save(order); notifications.send(order.id(),"Order confirmed");}
 public void recordPayment(RecordPayment command){Order order=load(command.orderId()); order.recordPayment(command.amount(),clock.now()); repository.save(order); notifications.send(order.id(),"Payment recorded");}
 public void cancel(CancelOrder command){Order order=load(command.orderId()); order.cancel(command.reason(),clock.now()); repository.save(order); notifications.send(order.id(),"Order cancelled");}
 private Order load(String id){return repository.findById(id).orElseThrow(()->new InvalidOrderException("Order not found: "+id));}
}
