package com.pos.service;

import com.pos.entity.Transaction;
import com.pos.repository.TransactionRepository;

public class TransactionService {
    private TransactionRepository repo = new TransactionRepository();

    public void saveTransaction(Transaction t) {
        try {
            repo.save(t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}