package ua.khpi.oop.lab06.model;

import java.time.LocalDateTime;

public abstract class Order {
    protected final String orderId;
    protected final double baseAmount;
    protected final LocalDateTime createdAt;

    protected Order(String orderId, double baseAmount) {
        this.orderId = orderId;
        this.baseAmount = baseAmount;
        this.createdAt = LocalDateTime.now();
    }

    public String getSummary() {
        return String.format("Замовлення %s від %s. Базова ціна: %.2f",
                orderId, createdAt, baseAmount);
    }

    public abstract double calculateFinalPrice();
}