package ua.khpi.oop.lab04;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RepairServiceTest {

    private Customer customer;

    @BeforeMethod
    public void setUp() {
        // Створюємо свіжого клієнта перед кожним тестом
        customer = new Customer("C-100", "Кочетков Максим");
    }

    // 1. Параметризований тест
    @DataProvider(name = "devices")
    public Object[][] deviceData() {
        return new Object[][] {
                {"Айфон 15", "ORD-001"},
                {"Самсунг S23", "ORD-002"},
                {"Сяомі Mi 13", "ORD-003"}
        };
    }

    @Test(dataProvider = "devices")
    public void testOrderCreation(String name, String id) {
        RepairOrder order = new RepairOrder(id, name, customer);
        Assert.assertNotNull(order, "Об'єкт не створено");
        Assert.assertTrue(order.toString().contains(name), "Назва пристрою відсутня в описі");
    }

    // 2. Тест логіки агрегації
    @Test
    public void testAddOrderToCustomer() {
        RepairOrder order = new RepairOrder("ID-99", "Макбук", customer);
        customer.addOrder(order);
        // У TestNG: Assert.assertEquals(actual, expected)
        Assert.assertEquals(customer.getOrdersCount(), 1, "Кількість замовлень має бути 1");
    }

    // 3. Тест на очікувану помилку
    // Перевіряємо, що конструктор кидає NullPointerException, якщо клієнт null
    @Test(expectedExceptions = NullPointerException.class)
    public void testNullCustomerThrowsException() {
        new RepairOrder("ERR-01", "Зламаний телефон", null);
    }
}