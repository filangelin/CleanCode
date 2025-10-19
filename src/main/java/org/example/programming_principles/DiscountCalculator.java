package org.example.programming_principles;

public class DiscountCalculator {
    public double calculateDiscount(double price, boolean isLoyalCustomer, boolean isFirstPurchase, boolean hasCoupon) {
        double discount = 0.0;
        if (isLoyalCustomer && isFirstPurchase) discount = 0.10;
        else if (isLoyalCustomer) discount = 0.05;
        else if (hasCoupon) discount = 0.07;
        else discount = 0.02;

        return price - price * discount;
    }
}
