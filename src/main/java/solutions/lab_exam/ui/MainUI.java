package solutions.lab_exam.ui;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.persistence.*;
import solutions.lab_exam.repositories.OrderRepository;
import solutions.lab_exam.repositories.OrderRepositoryImpl;
import solutions.lab_exam.repositories.UserRepository;
import solutions.lab_exam.repositories.UserRepositoryImpl;
import solutions.lab_exam.services.OrderService;
import solutions.lab_exam.services.OrderServiceImpl;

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


    }
}
