package week11_spring_rest_application.repositories;

import week11_spring_rest_application.dtos.OrderDto;
import week11_spring_rest_application.entities.Order;
import week11_spring_rest_application.entities.OrderDetail;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Optional<OrderDto> getOrder(int orderNumber);
    List<OrderDto> getOrdersForCustomer(int customerNumber);
    int addOrder(Order order, List<OrderDetail> orderDetails);
}
