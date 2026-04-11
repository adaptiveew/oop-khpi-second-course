package ua.khpi.oop.lab03;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє клієнта сервісного центру.
 * У Лабораторній роботі №2 реалізовано зв'язок Агрегації (1:N):
 * один клієнт може мати список замовлень на ремонт.
 * * @author Кочетков Максим
 */
public class Customer {
    private String id;
    private String fullName;

    /** * Список замовлень клієнта.
     * Реалізація зв'язку Агрегація.
     */
    private List<RepairOrder> orders;

    /**
     * Конструктор для створення нового клієнта.
     * @param id унікальний ідентифікатор клієнта
     * @param name повне ім'я клієнта
     */
    public Customer(String id, String name) {
        this.id = id;
        this.fullName = name;
        // Ініціалізуємо порожній список при створенні клієнта
        this.orders = new ArrayList<>();
    }

    /**
     * Додає нове замовлення до списку замовлень даного клієнта.
     * @param order об'єкт замовлення
     */
    public void addOrder(RepairOrder order) {
        if (order != null) {
            orders.add(order);
        }
    }

    /**
     * Повертає список усіх замовлень клієнта.
     * @return список об'єктів RepairOrder
     */
    public List<RepairOrder> getOrders() {
        // Повертаємо копію списку для кращої інкапсуляції
        return new ArrayList<>(orders);
    }

    /**
     * Обчислює загальну кількість замовлень клієнта.
     * @return кількість замовлень
     */
    public int getOrdersCount() {
        return orders.size();
    }

    @Override
    public String toString() {
        return fullName + " (ID: " + id + "), замовлень у базі: " + getOrdersCount();
    }
}
