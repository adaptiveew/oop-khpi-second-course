package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderPolymorphismTest {

    @Test
    void shouldCalculateCorrectPricesForDifferentTypes() {
        // Тестуємо через базовий тип
        Order standard = new StandardOrder("S1", 1000.0);
        Order express = new ExpressOrder("E1", 1000.0);
        Order gift = new GiftOrder("G1", 1000.0);

        // Перевіряємо логіку розрахунків
        assertEquals(1050.0, standard.calculateFinalPrice(), "Standard order price mismatch");
        assertEquals(1300.0, express.calculateFinalPrice(), "Express order price mismatch");
        assertEquals(1075.0, gift.calculateFinalPrice(), "Gift order price mismatch");
    }

    @Test
    void shouldIncludeOrderIdInSummary() {
        Order order = new StandardOrder("TEST-ID", 100.0);
        assertTrue(order.getSummary().contains("TEST-ID"), "Summary should contain Order ID");
    }
}