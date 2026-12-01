package week11_spring_rest_application.services;

import week11_spring_rest_application.dtos.OrderDto;
import week11_spring_rest_application.dtos.OrderToBeAddedDto;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    int placeOrder(OrderToBeAddedDto orderToBeAdded);
    Optional<OrderDto> getOrder(int orderNum);
    List<OrderDto> getOrdersForCustomer(int customerNumber);
}
