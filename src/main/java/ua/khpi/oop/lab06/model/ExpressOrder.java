package ua.khpi.oop.lab06.model;

public class ExpressOrder extends Order {
    public ExpressOrder(String id, double amount) { super(id, amount); }

    @Override
    public double calculateFinalPrice() {
        return (baseAmount * 1.2) + 100.0;
    }
}