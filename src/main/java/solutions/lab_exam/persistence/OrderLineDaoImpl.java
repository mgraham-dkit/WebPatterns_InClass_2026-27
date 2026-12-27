package solutions.lab_exam.persistence;

import solutions.lab_exam.entities.OrderLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderLineDaoImpl implements OrderLineDao{
    private static final Logger LOG = LoggerFactory.getLogger(OrderLineDaoImpl.class);
    private Connector connector;

    public OrderLineDaoImpl(Connector connector){
        this.connector = connector;
    }

    public void closeConnection(){
        connector.freeConnection();
    }

    private OrderLine mapOrderLineRow(ResultSet rs) throws SQLException {
        return new OrderLine(
                rs.getInt("orderNumber"),
                rs.getString("productCode"),
                rs.getInt("quantityOrdered"),
                rs.getDouble("priceEach"),
                rs.getInt("orderLineNumber")
        );
    }


    public List<OrderLine> getOrderLinesForOrder(int orderNumber){
        Connection conn = connector.getConnection();
        ArrayList<OrderLine> orderLines = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement("SELECT * FROM orderlines WHERE orderNumber = ?")) {
            ps.setInt(1, orderNumber);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                   OrderLine orderLine = mapOrderLineRow(rs);
                   orderLines.add(orderLine);
                }
            }catch(SQLException e){
                LOG.error("getOrderLinesForOrder(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
                return null;
            }
        }catch(SQLException e){
            LOG.error("getOrderLinesForOrder() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
            return null;
        }
        return orderLines;
    }

    @Override
    public List<OrderLine> getOrderLinesForProduct(String productCode) {
        Connection conn = connector.getConnection();
        ArrayList<OrderLine> orderLines = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement("SELECT * FROM orderlines WHERE productCode = ?")) {
            ps.setString(1, productCode);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    OrderLine orderLine = mapOrderLineRow(rs);
                    orderLines.add(orderLine);
                }
            }catch(SQLException e){
                LOG.error("getOrderLinesForProduct(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
                return null;
            }
        }catch(SQLException e){
            LOG.error("getOrderLinesForProduct() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
            return null;
        }
        return orderLines;
    }

    public static void main() throws SQLException {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        OrderLineDao orderLineDao = new OrderLineDaoImpl(connector);

        int orderNumber = 10104;
        List<OrderLine> orderLines = orderLineDao.getOrderLinesForOrder(orderNumber);

        for(OrderLine orderLine: orderLines){
            System.out.println(orderLine);
        }

        System.out.println("---------------------------");
        String prodCode = "S18_2238";
        orderLines = orderLineDao.getOrderLinesForProduct(prodCode);

        for(OrderLine orderLine: orderLines){
            System.out.println(orderLine);
        }

        System.out.println("---------------------------");
        String fakeProdCode = "S18_8";
        orderLines = orderLineDao.getOrderLinesForProduct(fakeProdCode);

        for(OrderLine orderLine: orderLines){
            System.out.println(orderLine);
        }
    }
}
