package ua.khpi.oop.lab04;

import java.util.Objects;

/**
 * Клас представляє заявку на ремонт техніки.
 * Лабораторна робота №4: додано валідацію вхідних даних.
 * @author Кочетков Максим
 */
public class RepairOrder {
    private String orderId;
    private String deviceName;
    private boolean isFixed;
    private Customer customer;
    private Technician technician;

    /**
     * Скорочений конструктор.
     */
    public RepairOrder(String orderId, String deviceName, Customer customer) {
        this(orderId, deviceName, false, customer);
    }

    /**
     * Повний конструктор.
     * Додано перевірку на null
     */
    public RepairOrder(String orderId, String deviceName, boolean isFixed, Customer customer) {
        // Валідація
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("ID замовлення не може бути порожнім");
        }
        if (deviceName == null || deviceName.isBlank()) {
            throw new IllegalArgumentException("Назва пристрою не може бути порожньою");
        }
        if (customer == null) {
            throw new NullPointerException("Об'єкт клієнта не може бути null");
        }

        this.orderId = orderId;
        this.deviceName = deviceName;
        this.isFixed = isFixed;
        this.customer = customer;
    }

    /**
     * Призначає майстра для виконання даного замовлення.
     * @param technician об'єкт майстра
     */
    public void assignTechnician(Technician technician) {
        this.technician = technician;
    }

    /**
     * Позначає ремонт як успішно завершений.
     */
    public void completeRepair() {
        this.isFixed = true;
    }

    // Геттер для тестів
    public boolean isFixed() {
        return isFixed;
    }

    @Override
    public String toString() {
        String techInfo = (technician != null) ? ", Майстер: " + technician : ", Майстер не призначений";
        return "Заявка #" + orderId + " [" + deviceName + "], Статус: " +
                (isFixed ? "Готово" : "У роботі") + techInfo + ", Клієнт: " + customer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RepairOrder that)) return false;
        return Objects.equals(orderId, that.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }
}