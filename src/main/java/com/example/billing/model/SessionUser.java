package com.example.billing.model;

import java.io.Serializable;

public record SessionUser(long id, String username, String role) implements Serializable {

    public static final String KEY = "billing.user";
}
