package org.acme;

import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class AccountConsumer {
    @Incoming("accounts")
    public void consume(JsonObject jsonObject){
        Account account = jsonObject.mapTo(Account.class);
        System.out.println("Received account: " + account.getEmail());
    }
}
