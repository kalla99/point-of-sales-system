package com.pos.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran tunai sebesar: Rp " + amount);
    }
}