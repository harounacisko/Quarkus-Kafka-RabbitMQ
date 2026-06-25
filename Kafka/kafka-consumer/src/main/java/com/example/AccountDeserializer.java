package com.example;

import io.quarkus.kafka.client.serialization.ObjectMapperDeserializer;

public class AccountDeserializer extends ObjectMapperDeserializer<Account> {
    public AccountDeserializer(){
        super(Account.class);
    }
}
