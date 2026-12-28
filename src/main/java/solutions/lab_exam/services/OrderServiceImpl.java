package solutions.lab_exam.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.dtos.OrderDto;
import solutions.lab_exam.repositories.OrderRepository;
import solutions.lab_exam.repositories.OrderRepositoryImpl;
import solutions.lab_exam.repositories.UserRepository;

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
        return List.of();
    }
}
