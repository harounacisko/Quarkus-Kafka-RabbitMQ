package org.acme;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class AccountProducer {


    @Inject
    @Channel("accounts")
    Emitter<Account> emitter;

    public void sendAccount(Account account) throws JsonProcessingException {
        emitter.send(account);
    }
}
