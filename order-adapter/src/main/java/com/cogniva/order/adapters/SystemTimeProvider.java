package com.cogniva.order.adapters;
import com.cogniva.order.application.ports.TimeProvider; import java.time.Instant;
public class SystemTimeProvider implements TimeProvider { public Instant now(){return Instant.now();} }
