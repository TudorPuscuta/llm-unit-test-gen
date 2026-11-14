
package it.unife.prova;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class OrderServiceLlmTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void testTotalPrice_CustomerWithSeveralOrders() {
        long customerId = 123L;
        Order order1 = new Order("Product A", 2, 100);
        Order order2 = new Order("Product B", 3, 200);
        List<Order> orders = Arrays.asList(order1, order2);

        when(repository.findByCustomer(customerId)).thenReturn(orders);

        long totalPrice = orderService.totalPrice(customerId);

        assertEquals(800L, totalPrice);
    }

    @Test
    void testTotalPrice_CustomerWithEmptyList() {
        long customerId = 456L;
        List<Order> orders = List.of();

        when(repository.findByCustomer(customerId)).thenReturn(orders);

        long totalPrice = orderService.totalPrice(customerId);

        assertEquals(0L, totalPrice);
    }

    @Test
    void testTotalPrice_UnknownCustomer() {
        long customerId = 789L;
        when(repository.findByCustomer(customerId)).thenReturn(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            orderService.totalPrice(customerId);
        });

        assertEquals("Cliente sconosciuto: 789", exception.getMessage());
    }
}


