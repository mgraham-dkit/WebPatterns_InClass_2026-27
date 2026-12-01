package week11_spring_rest_application.persistence;

import week11_spring_rest_application.entities.Order;

import java.util.List;

public interface OrderDao {
    Order getOrderByOrderNumber(int orderNumber);
    List<Order> getOrdersByCustomerNumber(int customerNum);
    boolean addOrder(Order order);
}
