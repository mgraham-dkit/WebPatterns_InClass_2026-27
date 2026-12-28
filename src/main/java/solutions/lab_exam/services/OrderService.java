package solutions.lab_exam.services;

import solutions.lab_exam.dtos.OrderDto;

import java.util.List;

public interface OrderService {
    List<OrderDto> getOrdersForProduct(String productCode, int userId);
}
