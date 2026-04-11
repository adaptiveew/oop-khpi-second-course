package ua.khpi.oop.lab01;

/**
 * Клас, що представляє клієнта сервісного центру.
 * Зберігає ідентифікатор та повне ім'я клієнта.
 * @author Кочетков Максим
 */
public class Customer {
    private String id;
    private String fullName;

    /**
     * Конструктор для створення нового клієнта.
     * @param id унікальний ідентифікатор клієнта
     * @param name повне ім'я клієнта
     */
    public Customer(String id, String name) {
        this.id = id;
        this.fullName = name;
    }

    @Override
    public String toString() {
        return fullName + " (ID: " + id + ")";
    }
}