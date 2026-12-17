package com.cogniva.order.application.ports;
import com.cogniva.order.domain.Order; import java.util.Optional;
public interface OrderRepository { void save(Order order); Optional<Order> findById(String id); boolean existsById(String id); void deleteById(String id); }
