package ua.khpi.oop.lab01;

/**
 * Головний клас для демонстрації роботи програми.
 * Виконує створення об'єктів, перевірку методів equals, hashCode та toString.
 * @author Кочетков Максим
 */
public class Main {
    public static void main(String[] args) {
        // Створення клієнта та майстра
        Customer client = new Customer("C-01", "Іван Петров");
        Technician tech = new Technician("T-800", "Олександр Майстер");

        // Створення двох об'єктів з однаковим ID для демонстрації equals
        RepairOrder order1 = new RepairOrder("ORD-101", "iPhone 13", client);
        RepairOrder order2 = new RepairOrder("ORD-101", "iPhone 13", true, client);

        // Демонстрація предметної логіки
        order1.assignTechnician(tech);
        System.out.println("До завершення: " + order1);

        order1.completeRepair();
        System.out.println("Після завершення: " + order1);

        // Перевірка спеціальних методів
        System.out.println("\n--- Перевірка спеціальних методів ---");
        System.out.println("Порівняння об'єктів з однаковим ID (equals): " + order1.equals(order2));
        System.out.println("Хеш-код 1: " + order1.hashCode());
        System.out.println("Хеш-код 2: " + order2.hashCode());
    }
}