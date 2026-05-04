package ua.khpi.oop.lab06.model;

public class StandardOrder extends Order {
    public StandardOrder(String id, double amount) { super(id, amount); }

    @Override
    public double calculateFinalPrice() {
        return baseAmount + 50.0;
    }
}