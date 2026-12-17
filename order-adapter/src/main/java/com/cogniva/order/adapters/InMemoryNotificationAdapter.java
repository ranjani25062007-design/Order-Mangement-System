package com.cogniva.order.adapters;
import com.cogniva.order.application.ports.NotificationPort; import java.util.*;
public class InMemoryNotificationAdapter implements NotificationPort { private final List<String> messages=new ArrayList<>(); public void send(String orderId,String message){messages.add(orderId+": "+message);} public List<String> messages(){return List.copyOf(messages);} }
