package solutions.lab_exam.persistence;

import solutions.lab_exam.entities.Order;

import java.util.List;

public interface OrderDao {
    List<Order> getAllOrdersForUser(int userID);
    Order getOrderDetails(int orderNumber);
}
