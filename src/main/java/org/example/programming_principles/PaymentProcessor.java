package org.example.programming_principles;

public abstract class PaymentProcessor {
    abstract void processPayment(double amount);
}

class CredicCardPaymentProcessor extends PaymentProcessor {
    @Override
    void processPayment(double amount) {
        System.out.println("Оплата кредитной картой на сумму " + amount);
    }
}

class PayPalPaymentProcessor extends PaymentProcessor {
    @Override
    void processPayment(double amount) {
        System.out.println("Оплата через PayPal на сумму " + amount);
    }
}

class BitcoinPaymentProcessor extends PaymentProcessor {
    @Override
    void processPayment(double amount) {
        System.out.println("Оплата Bitcoin на сумму " + amount);
    }
}