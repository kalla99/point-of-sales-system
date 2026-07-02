package com.pos.strategy;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran dengan Kartu Kredit sebesar: Rp" + amount);
    }
}