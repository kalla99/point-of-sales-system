package com.pos.entity;

import java.util.Date;

public class Transaction {
    private int id;
    private int customerId;
    private Date transactionDate;
    private double totalAmount;

    public Transaction(int id, int customerId, double totalAmount) {
        this.id = id;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.transactionDate = new Date();
    }
}