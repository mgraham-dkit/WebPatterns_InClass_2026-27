package solutions.lab_exam.repositories;

import solutions.lab_exam.dtos.OrderDto;

import java.util.List;

public interface OrderRepository {
    List<OrderDto> getOrdersForProduct(String productCode);
}
