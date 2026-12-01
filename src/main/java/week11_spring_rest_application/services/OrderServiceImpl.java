package week11_spring_rest_application.services;

import org.springframework.stereotype.Service;
import week11_spring_rest_application.dtos.OrderDetailDto;
import week11_spring_rest_application.dtos.OrderDto;
import week11_spring_rest_application.dtos.OrderToBeAddedDto;
import week11_spring_rest_application.entities.Order;
import week11_spring_rest_application.entities.OrderDetail;
import week11_spring_rest_application.repositories.OrderRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Places a new order for a customer and returns the generated order number.
     */
    public int placeOrder(OrderToBeAddedDto orderToBeAdded) {
        if(orderToBeAdded == null){
            throw new IllegalArgumentException("Order to be added cannot be null");
        }
        // Extract components from DTO supplied by controller
        int orderNum = orderToBeAdded.orderNumber();
        int customerNumber = orderToBeAdded.customerNumber();
        LocalDateTime requiredDate = orderToBeAdded.requiredDate();
        List<OrderDetailDto> items = orderToBeAdded.items();
        String comments = orderToBeAdded.comments();

        if (orderNum <= 0) {
            throw new IllegalArgumentException("A valid order number must be supplied");
        }
        if (customerNumber <= 0) {
            throw new IllegalArgumentException("A valid customer number must be supplied");
        }
        if (requiredDate == null || requiredDate.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Required date must be today or in the future");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item");
        }

        // Create the Order entity. The database generates the order number.
        Order order = new Order(orderNum, LocalDateTime.now(), requiredDate,null, "In Process", comments, customerNumber
        );

        // Convert the requested order items into OrderDetail entities.
        List<OrderDetail> orderDetails = new ArrayList<>();
        int orderLineNumber = 1;

        // Validate all order detail information before adding it
        for (OrderDetailDto item : items) {
            if (item == null || item.product() == null) {
                throw new IllegalArgumentException("Order items and products cannot be null");
            }
            if (item.product().productCode() == null || item.product().productCode().isBlank()) {
                throw new IllegalArgumentException("Each order item must have a product code");
            }
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("Order item quantity must be greater than zero");
            }
            if (item.price() < 0) {
                throw new IllegalArgumentException("Order item price cannot be negative");
            }

            // Note: A dummy orderNumber is used here - the repository will replace this
            // with the generated order number.
            OrderDetail orderDetail = new OrderDetail(0,  item.product().productCode(), item.quantity(), item.price(), orderLineNumber++
            );
            orderDetails.add(orderDetail);
        }

        // Call repository to handle actually adding the order
        // Return status value
        return orderRepository.addOrder(order, orderDetails);
    }

    public Optional<OrderDto> getOrder(int orderNumber){
        if(orderNumber <= 0){
            return Optional.empty();
        }

        return orderRepository.getOrder(orderNumber);
    }

    public List<OrderDto> getOrdersForCustomer(int customerNumber){
        if(customerNumber <= 0){
            return null;
        }

        return orderRepository.getOrdersForCustomer(customerNumber);
    }
}
