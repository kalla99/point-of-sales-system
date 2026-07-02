package com.pos.controller;

import com.pos.entity.Transaction;
import com.pos.service.TransactionService;

public class TransactionController {
    private TransactionService service = new TransactionService();

    public void processTransaction(int customerId, double amount) {
        Transaction t = new Transaction(0, customerId, amount);
        service.saveTransaction(t);
    }
}