package solutions.lab_exam.ui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.dtos.OrderDto;
import solutions.lab_exam.dtos.OrderLineDto;
import solutions.lab_exam.persistence.*;
import solutions.lab_exam.repositories.OrderRepository;
import solutions.lab_exam.repositories.OrderRepositoryImpl;
import solutions.lab_exam.repositories.UserRepository;
import solutions.lab_exam.repositories.UserRepositoryImpl;
import solutions.lab_exam.services.OrderService;
import solutions.lab_exam.services.OrderServiceImpl;

import java.util.List;
import java.util.Scanner;

public class MainUI {
    private static final Logger LOG = LoggerFactory.getLogger(MainUI.class);

    private static OrderService configureService(String propertiesFileName){
        Connector connector = new MySqlConnector(propertiesFileName);
        OrderDao orderDao = new OrderDaoImpl(connector);
        OrderLineDao orderLineDao = new OrderLineDaoImpl(connector);
        ProductDao productDao = new ProductDaoImpl(connector);
        UserDao userDao = new UserDaoImpl(connector);

        UserRepository userRepo = new UserRepositoryImpl(userDao);
        OrderRepository orderRepo = new OrderRepositoryImpl(orderDao, orderLineDao, productDao);

        return new OrderServiceImpl(orderRepo, userRepo);
    }

    static void main(String[] args) {
        OrderService orderService = configureService("lab_exam/properties/database.properties");

        Scanner input = new Scanner(System.in);
        System.out.println("Enter product code: ");
        String productCode = input.nextLine();

        boolean validUserId = false;
        int userId = 0;
        while(!validUserId){
            System.out.println("Enter user id: ");

            if(input.hasNextInt()){
                userId = input.nextInt();
                validUserId = true;
            }else{
                System.out.println("Please enter an integer for user ID");
                input.nextLine();
            }
        }

        List<OrderDto> orderDtos = orderService.getOrdersForProduct(productCode, userId);

        if(orderDtos == null){
            System.out.println("No results found");
        }else {
            for (OrderDto orderDto : orderDtos) {
                System.out.println("Order number: " + orderDto.orderNumber());
                System.out.println("Date: " + orderDto.orderDate());
                System.out.println("Ordered by: " + orderDto.userId());
                System.out.println("Items: ");
                for (OrderLineDto ol : orderDto.orderLines()) {
                    System.out.println("Order line #: " + ol.orderLineNumber());
                    System.out.println("\tProduct ordered: " + ol.productName());
                    System.out.println("\tQuantity ordered: " + ol.quantityOrdered());
                    System.out.println("\tPrice: €" + ol.priceEach());
                }
            }
        }
    }
}
