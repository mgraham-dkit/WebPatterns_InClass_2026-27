package solutions.lab_exam.persistence;

import solutions.lab_exam.entities.OrderLine;

import java.util.List;

public interface OrderLineDao {
    List<OrderLine> getOrderLinesForOrder(int orderNumber);
    List<OrderLine> getOrderLinesForProduct(String productCode);
}
