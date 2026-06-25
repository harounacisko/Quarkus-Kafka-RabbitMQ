package com.example;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

@Path("account")
public class ProducerResource {
    @Inject
    AccountProducer accountProducer;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void send(Account account) {
        accountProducer.send(account);
    }
}
