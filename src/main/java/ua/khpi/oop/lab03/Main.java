package ua.khpi.oop.lab03;

/**
 * Головний клас для Лабораторної роботи №3.
 * Демонструє вимоги до системи та реалізацію зв'язків між об'єктами.
 * @author Кочетков Максим
 */
public class Main {
    public static void main(String[] args) {
        // Створення базових об'єктів
        Customer client = new Customer("C-01", "Іван Петров");
        Technician tech = new Technician("T-800", "Олександр Майстер");

        // Створення замовлень
        RepairOrder order1 = new RepairOrder("ORD-101", "iPhone 13", client);
        RepairOrder order2 = new RepairOrder("ORD-102", "iPad Pro", client);

        // Реалізація агрегації: додаємо замовлення до списку клієнта
        client.addOrder(order1);
        client.addOrder(order2);

        // Призначення майстра
        order1.assignTechnician(tech);
        order2.assignTechnician(tech);

        // Зміна статусу
        order1.completeRepair();

        // Результати роботи системи
        System.out.println("=== Звіт по клієнту ===");
        System.out.println(client); // Показує кількість замовлень

        System.out.println("\n=== Список замовлень клієнта ===");
        // Вивід усіх замовлень зі списку клієнта
        for (RepairOrder order : client.getOrders()) {
            System.out.println("- " + order);
        }

        // Перевірка спеціальних методів
        System.out.println("\n--- Технічна перевірка ---");
        RepairOrder duplicateOrder = new RepairOrder("ORD-101", "iPhone 13", client);
        System.out.println("Співпадіння ID (ORD-101): " + order1.equals(duplicateOrder));
    }
}
