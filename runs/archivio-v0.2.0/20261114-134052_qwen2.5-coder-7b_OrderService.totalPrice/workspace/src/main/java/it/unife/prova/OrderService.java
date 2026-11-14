package it.unife.prova;

import java.util.List;

public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public long totalPrice(long customerId) {
        List<Order> orders = repository.findByCustomer(customerId);
        if (orders == null) {
            throw new IllegalArgumentException("Cliente sconosciuto: " + customerId);
        }
        long total = 0;
        for (Order o : orders) {
            total += o.quantity() * o.unitPriceCents();
        }
        return total;
    }
}