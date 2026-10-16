package com.example.billing.model;

import java.math.BigDecimal;

public record Invoice(long id, String supplier, BigDecimal amount, String status, long createdBy, String issuedOn) {
}
