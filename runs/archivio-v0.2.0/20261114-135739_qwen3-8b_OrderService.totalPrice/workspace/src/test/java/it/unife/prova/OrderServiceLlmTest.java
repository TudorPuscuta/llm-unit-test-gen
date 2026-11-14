package it.unife.prova;

import it.unife.prova.Order;
import it.unife.prova.OrderRepository;
import it.unife.prova.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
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

    @Test
    public void testTotalPrice_CustomerNotFound() {
        long customerId = 123;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            orderService.totalPrice(customerId);
        });

        assertEquals("Cliente sconosciuto: 123", exception.getMessage());
    }

    @Test
    public void testTotalPrice_EmptyOrders() {
        long customerId = 456;
        when(repository.findByCustomer(customerId)).thenReturn(Collections.emptyList());

        long result = orderService.totalPrice(customerId);

        assertEquals(0, result);
    }

    @Test
    public void testTotalPrice_ZeroQuantity() {
        long customerId = 789;
        Order order = new Order("Product", 0, 100L);
        when(repository.findByCustomer(customerId)).thenReturn(List.of(order));

        long result = orderService.totalPrice(customerId);

        assertEquals(0, result);
    }

    @Test
    public void testTotalPrice_PositiveValues() {
        long customerId = 101;
        Order order1 = new Order("Product1", 2, 100L);
        Order order2 = new Order("Product2", 3, 200L);
        when(repository.findByCustomer(customerId)).thenReturn(List.of(order1, order2));

        long result = orderService.totalPrice(customerId);

        assertEquals(200 + 600, result);
    }

    @Test
    public void testTotalPrice_NegativeQuantity() {
        long customerId = 202;
        Order order = new Order("Product", -5, 100L);
        when(repository.findByCustomer(customerId)).thenReturn(List.of(order));

        long result = orderService.totalPrice(customerId);

        assertEquals(-500, result);
    }

    @Test
    public void testTotalPrice_NegativeUnitPrice() {
        long customerId = 303;
        Order order = new Order("Product", 10, -50L);
        when(repository.findByCustomer(customerId)).thenReturn(List.of(order));

        long result = orderService.totalPrice(customerId);

        assertEquals(-500, result);
    }

    @Test
    public void testTotalPrice_NullOrder() {
        long customerId = 404;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            orderService.totalPrice(customerId);
        });

        assertEquals("Cliente sconosciuto: 404", exception.getMessage());
    }
}
