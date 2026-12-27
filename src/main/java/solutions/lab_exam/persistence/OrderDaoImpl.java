package solutions.lab_exam.persistence;

import solutions.lab_exam.entities.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderDaoImpl implements OrderDao {
    private static final Logger LOG = LoggerFactory.getLogger(OrderDaoImpl.class);
    private Connector connector;

    public OrderDaoImpl(Connector connector){
        this.connector = connector;
    }

    public void closeConnection(){
        connector.freeConnection();
    }

    private static Order mapOrderRow(ResultSet rs) throws SQLException {
        int orderNumber = rs.getInt("orderNumber");
        int userID = rs.getInt("userID");

        java.sql.Timestamp timestamp = rs.getTimestamp("orderDate");
        LocalDateTime orderDate = timestamp.toLocalDateTime();

        return new Order(orderNumber, userID, orderDate);
    }

    @Override
    public List<Order> getAllOrdersForUser(int userID) {
        Connection conn = connector.getConnection();
        ArrayList<Order> orders = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement("SELECT * FROM orders WHERE userID = ?")) {
            ps.setInt(1, userID);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    Order order = mapOrderRow(rs);
                    orders.add(order);
                }
            }catch(SQLException e){
                LOG.error("getAllOrdersForUser(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
                return null;
            }
        }catch(SQLException e){
            LOG.error("getAllOrdersForUser() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
            return null;
        }
        return orders;
    }

    @Override
    public Order getOrderDetails(int orderNumber) {
        Connection conn = connector.getConnection();
        Order order = null;

        try(PreparedStatement ps = conn.prepareStatement("SELECT * FROM orders WHERE orderNumber = ?")) {
            ps.setInt(1, orderNumber);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    order = mapOrderRow(rs);
                }
            }catch(SQLException e){
                LOG.error("getOrderDetails(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
                return null;
            }
        }catch(SQLException e){
            LOG.error("getOrderDetails() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
            return null;
        }
        return order;
    }

    public static void main() throws SQLException {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        OrderDao orderDao = new OrderDaoImpl(connector);

        List<Order> orders = orderDao.getAllOrdersForUser(1);
        for(Order o: orders){
            System.out.println(o.orderNumber() + " was ordered on " + o.getFormattedOrderDate());
        }


        Scanner input = new Scanner(System.in);
        System.out.print("Enter order ID to view details: ");
        int orderId = input.nextInt();
        Order order = orderDao.getOrderDetails(orderId);
        if(order == null){
            System.out.println("No order found matching id #" + orderId);
        }else{
            System.out.println("Details for order #" + orderId);
            System.out.println("Order number: " + order.orderNumber());
            System.out.println("Ordered on: " + order.getFormattedOrderDate());
            System.out.println("Ordered by: " + order.userId() + " (user id)");
        }
    }
}
