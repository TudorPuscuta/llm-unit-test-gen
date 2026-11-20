package it.unife.prova;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(repository);
    }

    @Test
    void totalPrice_returns_correct_total_when_orders_exist() {
        // Arrange
        long customerId = 1L;
        Order order1 = new Order("ProductA", 2, 100L);
        Order order2 = new Order("ProductB", 3, 200L);
        List<Order> orders = List.of(order1, order2);

        when(repository.findByCustomer(customerId)).thenReturn(orders);

        // Act & Assert
        long expectedTotal = (2L * 100L) + (3L * 200L);
        assertEquals(expectedTotal, orderService.totalPrice(customerId));
    }

    @Test
    void totalPrice_throws_exception_when_repository_returns_null() {
        // Arrange
        long customerId = 1L;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            orderService.totalPrice(customerId)
        );
        assertEquals("Cliente sconosciuto: " + customerId, exception.getMessage());
    }
}
