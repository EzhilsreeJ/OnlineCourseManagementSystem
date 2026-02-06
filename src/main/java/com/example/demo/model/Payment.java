package com.example.demo.model;

import java.time.LocalDateTime;

public class Payment {

    private int paymentId;
    private double amount;
    private String mode;
    private LocalDateTime paymentDate;

    public Payment(int paymentId, double amount, String mode) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.mode = mode;
        this.paymentDate = LocalDateTime.now();
    }

    public String getMode() {
        return mode;
    }
}
