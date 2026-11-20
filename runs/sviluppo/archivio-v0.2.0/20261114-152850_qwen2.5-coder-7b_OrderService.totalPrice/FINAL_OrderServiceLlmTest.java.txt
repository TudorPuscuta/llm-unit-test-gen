package it.unife.prova;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceLlmTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        // Reset the mock before each test
        reset(repository);
    }

    @Test
    public void testTotalPrice_NormalCase() {
        long customerId = 123;
        List<Order> orders = List.of(
            new Order("Product1", 2, 100),
            new Order("Product2", 3, 200)
        );
        when(repository.findByCustomer(customerId)).thenReturn(orders);

        long result = orderService.totalPrice(customerId);

        assertEquals(800, result);
        verify(repository, times(1)).findByCustomer(customerId);
    }

    @Test
    public void testTotalPrice_EmptyOrders() {
        long customerId = 123;
        when(repository.findByCustomer(customerId)).thenReturn(Collections.emptyList());

        long result = orderService.totalPrice(customerId);

        assertEquals(0, result);
        verify(repository, times(1)).findByCustomer(customerId);
    }

    @Test
    public void testTotalPrice_ZeroQuantity() {
        long customerId = 123;
        List<Order> orders = List.of(
            new Order("Product1", 0, 100),
            new Order("Product2", 3, 200)
        );
        when(repository.findByCustomer(customerId)).thenReturn(orders);

        long result = orderService.totalPrice(customerId);

        assertEquals(600, result);
        verify(repository, times(1)).findByCustomer(customerId);
    }

    @Test
    public void testTotalPrice_ZeroUnitPrice() {
        long customerId = 123;
        List<Order> orders = List.of(
            new Order("Product1", 2, 0),
            new Order("Product2", 3, 200)
        );
        when(repository.findByCustomer(customerId)).thenReturn(orders);

        long result = orderService.totalPrice(customerId);

        assertEquals(600, result);
        verify(repository, times(1)).findByCustomer(customerId);
    }

    @Test
    public void testTotalPrice_NullOrders() {
        long customerId = 123;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.totalPrice(customerId);
        });
        verify(repository, times(1)).findByCustomer(customerId);
    }
}
