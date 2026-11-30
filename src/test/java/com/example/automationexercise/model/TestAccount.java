package com.example.automationexercise.model;

import java.util.UUID;

public record TestAccount(String name, String email, String password) {
    public static TestAccount unique() {
        String id = UUID.randomUUID().toString().replace("-", "");
        return new TestAccount("Automation Tester", "ae-" + id + "@example.com", "TestPassword!123");
    }
}
