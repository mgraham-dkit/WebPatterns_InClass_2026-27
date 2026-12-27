package solutions.lab_exam.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.dtos.OrderDto;
import solutions.lab_exam.dtos.OrderLineDto;
import solutions.lab_exam.entities.Order;
import solutions.lab_exam.entities.OrderLine;
import solutions.lab_exam.entities.Product;
import solutions.lab_exam.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    private static final Logger LOG = LoggerFactory.getLogger(OrderRepositoryImpl.class);
    private OrderDao orderDao;
    private OrderLineDao orderLineDao;
    private ProductDao productDao;

    public OrderRepositoryImpl(OrderDao orderDao, OrderLineDao orderLineDao, ProductDao productDao) {
        if (orderDao == null) {
            throw new IllegalArgumentException("OrderDao cannot be null");
        }

        if (orderLineDao == null) {
            throw new IllegalArgumentException("OrderLineDao cannot be null");
        }

        if (productDao == null) {
            throw new IllegalArgumentException("ProductDao cannot be null");
        }

        this.orderDao = orderDao;
        this.orderLineDao = orderLineDao;
        this.productDao = productDao;
    }

    @Override
    public List<OrderDto> getOrdersForProduct(String productCode) {
        if(productCode == null){
            throw new IllegalArgumentException("Product code cannot be null");
        }

        List<OrderLine> orderLinesForProduct = orderLineDao.getOrderLinesForProduct(productCode);
        // Store list of all orders - this will hold the final result of the action
        List<OrderDto> orders = new ArrayList<>();

        // Store all order IDs - set prevents duplicates so we can skip orders we've already seen
        HashSet<Integer> orderIds = new HashSet<>();

        // Loop through all orderlines containing the specified product and gather up all of the order numbers
        for (OrderLine orderLine : orderLinesForProduct) {
            int currentOrderNumber = orderLine.orderNumber();
            // If we can't add this order line's order number, we've already dealt with it, so skip on
            if (!orderIds.add(currentOrderNumber)) {
                continue;
            }

            // Get the order associated with this order line
            Order currentOrder = orderDao.getOrderDetails(currentOrderNumber);

            // Get ALL order lines associated with this order
            List<OrderLine> currentOrderOrderLines = orderLineDao.getOrderLinesForOrder(currentOrderNumber);
            // Create a list to store the DTO versions of these order lines
            List<OrderLineDto> orderLineDtos = new ArrayList<>();

            // Loop through each order line and build its corresponding dto
            for (OrderLine currentOrderOrderLine : currentOrderOrderLines) {
                String currentProductCode = currentOrderOrderLine.productCode();
                // Get the product details for this order line
                Product currentProduct = productDao.getProductByCode(currentProductCode);
                // Build a DTO to hold all info for this order line (including product name, NOT product code)
                OrderLineDto currentOrderLine = new OrderLineDto(currentOrderNumber, currentProduct.productName(),
                        currentOrderOrderLine.quantityOrdered(), currentOrderOrderLine.priceEach(),
                        currentOrderOrderLine.orderLineNumber());
                orderLineDtos.add(currentOrderLine);
            }

            // Create an OrderDto to hold all details about this order:
            OrderDto orderDto = new OrderDto(currentOrderNumber, currentOrder.orderDate(), currentOrder.userId(),
                    orderLineDtos);

            // Add this order's information to the list
            orders.add(orderDto);
        }

        return orders;
    }

    static void main() {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        OrderDao orderDao = new OrderDaoImpl(connector);
        OrderLineDao orderLineDao = new OrderLineDaoImpl(connector);
        ProductDao productDao = new ProductDaoImpl(connector);

        OrderRepository orderRepo = new OrderRepositoryImpl(orderDao, orderLineDao, productDao);

        List<OrderDto> orderDtos = orderRepo.getOrdersForProduct("S12_3891");

        for (OrderDto orderDto : orderDtos) {
            System.out.println("Order number: " + orderDto.orderNumber());
            System.out.println("Date: " + orderDto.orderDate());
            System.out.println("Ordered by: " + orderDto.userId());
            System.out.println("Items: ");
            for (OrderLineDto ol : orderDto.orderLines()) {
                System.out.println("\tOrder line #: " + ol.orderLineNumber());
                System.out.println("\tProduct ordered: " + ol.productName());
                System.out.println("\tQuantity ordered: " + ol.quantityOrdered());
                System.out.println("\tPrice: €" + ol.priceEach());
            }
        }
    }
}
