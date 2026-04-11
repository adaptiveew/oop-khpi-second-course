package ua.khpi.oop.lab03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;

// Імпортуємо статичні методи для перевірок
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Модульне тестування системи керування сервісним центром")
class RepairServiceTest {

    private Customer customer;
    private Technician technician;

    @BeforeEach
    void setUp() {
        // Фікстура: створення свіжих об'єктів перед кожним окремим тестом
        customer = new Customer("C-01", "Іван Петров");
        technician = new Technician("T-800", "Олександр Майстер");
    }

    @Test
    @DisplayName("Перевірка додавання замовлень клієнту")
    void testAddOrder() {
        RepairOrder order = new RepairOrder("ORD-1", "iPhone 13", customer);
        customer.addOrder(order);

        assertEquals(1, customer.getOrdersCount(), "Кількість замовлень має бути 1");
        assertTrue(customer.getOrders().contains(order), "Список має містити додане замовлення");
    }

    @Test
    @DisplayName("Перевірка інкапсуляції (захист списку від змін ззовні)")
    void testGetOrdersEncapsulation() {
        RepairOrder order = new RepairOrder("ORD-1", "iPhone 13", customer);
        customer.addOrder(order);

        List<RepairOrder> ordersFromMethod = customer.getOrders();
        // Спробуємо очистити отриманий список ззовні
        ordersFromMethod.clear();

        // Перевіряємо, що внутрішній стан об'єкта не змінився
        assertEquals(1, customer.getOrdersCount(),
                "Оригінальний список у об'єкті Customer не повинен змінюватися через getter");
    }

    @Test
    @DisplayName("Перевірка логіки ремонту: призначення майстра та статус")
    void testRepairOrderLogic() {
        RepairOrder order = new RepairOrder("ORD-2", "MacBook", customer);

        // Перевірка початкового стану
        assertFalse(order.toString().contains("Майстер: Олександр"));

        order.assignTechnician(technician);
        order.completeRepair();

        // Перевірка результату через статус та наявність майстра
        assertTrue(order.toString().contains("Готово"), "Статус має бути 'Готово'");
        assertTrue(order.toString().contains("Олександр Майстер"), "В описі має бути ім'я майстра");
    }

    @Test
    @DisplayName("Перевірка порівняння замовлень за ID (equals/hashCode)")
    void testOrderEquality() {
        // Два різних об'єкти з однаковим ідентифікатором
        RepairOrder order1 = new RepairOrder("ORD-100", "Device A", customer);
        RepairOrder order2 = new RepairOrder("ORD-100", "Device B", customer);

        assertEquals(order1, order2, "Замовлення з однаковим ID мають бути рівними");
        assertEquals(order1.hashCode(), order2.hashCode(), "HashCode має бути однаковим");
    }

    @ParameterizedTest
    @DisplayName("Параметризований тест: створення замовлень для різних пристроїв")
    @ValueSource(strings = {"iPhone", "Samsung", "Xiaomi", "Nokia"})
    void testOrderCreationWithDifferentDevices(String deviceName) {
        // Перевірка створення об'єктів з різними вхідними даними
        RepairOrder order = new RepairOrder("ORD-PARAM", deviceName, customer);
        assertNotNull(order);
        assertTrue(order.toString().contains(deviceName));
    }

    @Test
    @DisplayName("Захист від некоректних вхідних даних (null)")
    void testAddNullOrder() {
        // Перевірка стійкості до порожніх значень
        customer.addOrder(null);
        assertEquals(0, customer.getOrdersCount(), "Список не повинен збільшуватися при null");
    }
}