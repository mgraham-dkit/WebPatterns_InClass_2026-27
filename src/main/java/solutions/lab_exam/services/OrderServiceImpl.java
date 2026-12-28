package solutions.lab_exam.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.dtos.OrderDto;
import solutions.lab_exam.dtos.OrderLineDto;
import solutions.lab_exam.persistence.*;
import solutions.lab_exam.repositories.OrderRepository;
import solutions.lab_exam.repositories.OrderRepositoryImpl;
import solutions.lab_exam.repositories.UserRepository;
import solutions.lab_exam.repositories.UserRepositoryImpl;

import java.util.List;

public class OrderServiceImpl implements OrderService{
    private static final Logger LOG = LoggerFactory.getLogger(OrderServiceImpl.class);
    private OrderRepository orderRepository;
    private UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository, UserRepository userRepository){
        if(orderRepository == null){
            throw new IllegalArgumentException("OrderRepository cannot be null");
        }

        if(userRepository == null){
            throw new IllegalArgumentException("UserRepository cannot be null");
        }

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<OrderDto> getOrdersForProduct(String productCode, int userId) {
        if(userId < 0){
            throw new IllegalArgumentException("User ID cannot be less than 0");
        }

        if(productCode == null || productCode.isBlank()){
            throw new IllegalArgumentException("Product code cannot be null or blank");
        }

        try {
            boolean isAdmin = userRepository.checkUserPermissions(userId);
            if (!isAdmin) {
                LOG.info("Non-admin ({}) attempted to retrieve orders for product {}", userId, productCode);
                return null;
            }

            List<OrderDto> orders = orderRepository.getOrdersForProduct(productCode);
            if (orders.isEmpty()) {
                LOG.info("No orders found containing {}", productCode);
            }

            return orders;
        }catch(Exception e){
            LOG.error("getOrdersForProduct: Error {} occurred", e.getClass(), e);
            return null;
        }
    }

    static void main() {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        OrderDao orderDao = new OrderDaoImpl(connector);
        OrderLineDao orderLineDao = new OrderLineDaoImpl(connector);
        ProductDao productDao = new ProductDaoImpl(connector);
        UserDao userDao = new UserDaoImpl(connector);

        UserRepository userRepo = new UserRepositoryImpl(userDao);
        OrderRepository orderRepo = new OrderRepositoryImpl(orderDao, orderLineDao, productDao);

        OrderService orderService = new OrderServiceImpl(orderRepo, userRepo);

        List<OrderDto> orderDtos = orderService.getOrdersForProduct("S12_3891", 1);

        if(orderDtos == null){
            System.out.println("No results found");
        }else {
            for (OrderDto orderDto : orderDtos) {
                System.out.println("Order number: " + orderDto.orderNumber());
                System.out.println("Date: " + orderDto.orderDate());
                System.out.println("Ordered by: " + orderDto.userId());
                System.out.println("Items: ");
                for (OrderLineDto ol : orderDto.orderLines()) {
                    System.out.println("Order line #: " + ol.orderLineNumber());
                    System.out.println("\tProduct ordered: " + ol.productName());
                    System.out.println("\tQuantity ordered: " + ol.quantityOrdered());
                    System.out.println("\tPrice: €" + ol.priceEach());
                }
            }
        }
    }
}
