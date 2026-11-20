package it.unife.prova;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.ArrayList;

@ExtendWith(MockitoExtension.class)
class OrderServiceLlmTest {

    private OrderRepository repository;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        repository = mock(OrderRepository.class);
        orderService = new OrderService(repository);
    }

    @Test
    void totalPrice_returnsCorrectSum_whenOrdersExist() {
        // Arrange
        long customerId = 123L;
        List<Order> orders = new ArrayList<>();
        Order order1 = new Order("ProductA", 2, 100L); // 2 * 100 = 200
        Order order2 = new Order("ProductB", 3, 50L);  // 3 * 50 = 150
        orders.add(order1);
        orders.add(order2);

        when(repository.findByCustomer(customerId)).thenReturn(orders);

        // Act
        long result = orderService.totalPrice(customerId);

        // Assert
        assertEquals(350L, result);
    }

    @Test
    void totalPrice_returnsZero_whenNoOrdersFound() {
        // Arrange
        long customerId = 456L;
        List<Order> emptyList = new ArrayList<>();
        when(repository.findByCustomer(customerId)).thenReturn(emptyList);

        // Act
        long result = orderService.totalPrice(customerId);

        // Assert
        assertEquals(0L, result);
    }

    @Test
    void totalPrice_throwsException_whenRepositoryReturnsNull() {
        // Arrange
        long customerId = 789L;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> orderService.totalPrice(customerId));
    }

    @Test
    void totalPrice_handlesEmptyOrderListExplicitly() {
        // Arrange
        long customerId = 10L;
        List<Order> emptyOrders = List.of();
        when(repository.findByCustomer(customerId)).thenReturn(emptyOrders);

        // Act
        long result = orderService.totalPrice(customerId);

        // Assert
        assertEquals(0L, result);
    }

    @Test
    void totalPrice_handlesSingleOrder() {
        // Arrange
        long customerId = 99L;
        Order singleOrder = new Order("SingleItem", 1, 250L);
        List<Order> orders = List.of(singleOrder);
        when(repository.findByCustomer(customerId)).thenReturn(orders);

        // Act
        long result = orderService.totalPrice(customerId);

        // Assert
        assertEquals(250L, result);
    }

    @Test
    void totalPrice_handlesLargeValues() {
        // Arrange
        long customerId = 100L;
        Order largeOrder = new Order("BigItem", 100000, 999999999L);
        List<Order> orders = List.of(largeOrder);
        when(repository.findByCustomer(customerId)).thenReturn(orders);

        // Act
        long result = orderService.totalPrice(customerId);

        // Assert
        assertEquals(100000 * 999999999L, result);
    }
}
