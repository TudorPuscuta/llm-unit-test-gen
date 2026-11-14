package it.unife.prova;
import java.util.List;

public interface OrderRepository {
    List<Order> findByCustomer(long customerId);
}
