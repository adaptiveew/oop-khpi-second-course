package ua.khpi.oop.lab06.model;

public class GiftOrder extends Order {
    public GiftOrder(String id, double amount) { super(id, amount); }

    @Override
    public double calculateFinalPrice() {
        return baseAmount + 75.0;
    }
}