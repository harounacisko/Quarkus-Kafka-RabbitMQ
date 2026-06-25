package com.example;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class KafkaConsumerService {
    @Incoming("messages-in")
    public void consume(Account account) {
        System.out.println("Received account: " + account.email());
    }
}
