package week11_spring_rest_application.persistence;


import week11_spring_rest_application.entities.OrderDetail;

import java.util.List;

public interface OrderDetailDao {
    List<OrderDetail> getOrderDetailsByOrderNumber(int orderNumber) ;
    boolean addOrderDetail(OrderDetail orderDetail);
}
