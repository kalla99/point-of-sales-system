package com.pos.controller;

import com.pos.strategy.*;

public class PaymentController {
    private PaymentProcessor processor = new PaymentProcessor();

    // Metode ini dipanggil saat user memilih metode pembayaran
    public void handlePayment(String type, double amount) {
        if (type.equalsIgnoreCase("CASH")) {
            processor.setStrategy(new CashPayment());
        } 
        // Anda bisa dengan mudah menambah metode lain di sini nanti
        
        processor.processPayment(amount);
    }
}