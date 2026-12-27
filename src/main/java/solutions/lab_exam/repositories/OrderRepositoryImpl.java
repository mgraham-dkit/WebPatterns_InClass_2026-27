package solutions.lab_exam.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.dtos.OrderDto;
import solutions.lab_exam.persistence.OrderDao;
import solutions.lab_exam.persistence.OrderLineDao;

import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    private static final Logger LOG = LoggerFactory.getLogger(OrderRepositoryImpl.class);
    private OrderDao orderDao;
    private OrderLineDao orderLineDao;
    private ProductDao productDao;

    public OrderRepositoryImpl(OrderDao orderDao, OrderLineDao orderLineDao, ProductDao productDao) {
        if (orderDao == null) {
            throw new IllegalArgumentException("OrderDao cannot be null");
        }

        if (orderLineDao == null) {
            throw new IllegalArgumentException("OrderLineDao cannot be null");
        }

        if (productDao == null) {
            throw new IllegalArgumentException("ProductDao cannot be null");
        }

        this.orderDao = orderDao;
        this.orderLineDao = orderLineDao;
        this.productDao = productDao;
    }

    @Override
    public List<OrderDto> getOrdersForProduct(String productCode) {
        return List.of();
    }
}
