package ua.khpi.oop.lab06.demo;

import ua.khpi.oop.lab06.model.*;

public class Main {
    public static void main(String[] args) {
        Order[] orders = {
                new StandardOrder("ORD-001", 1000.0),
                new ExpressOrder("ORD-002", 1000.0),
                new GiftOrder("ORD-003", 1000.0)
        };

        System.out.println("Демонстрація поліморфних викликів:");
        for (Order o : orders) {
            System.out.println(o.getSummary());
            System.out.println("Фінальна ціна до сплати: " + o.calculateFinalPrice() + " грн.");
            System.out.println("-------------------------------------------------");
        }
    }
}