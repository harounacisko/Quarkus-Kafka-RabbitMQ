package com.example;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class AccountProducer {
    @Inject
    @Channel("messages-out")
    Emitter<Account> emitter;

    public void send(Account account) {
        emitter.send(account);
    }

}
