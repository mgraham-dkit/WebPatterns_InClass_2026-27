package solutions.lab_exam.persistence;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import solutions.lab_exam.entities.Order;
import solutions.lab_exam.entities.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDaoImpl implements ProductDao{
    private static final Logger LOG = LoggerFactory.getLogger(ProductDaoImpl.class);
    private Connector connector;

    public ProductDaoImpl(Connector conn){
        if(conn == null){
            throw new IllegalArgumentException("Connector cannot be null");
        }

        this.connector = conn;
    }

    private static Product mapProductRow(ResultSet rs) throws SQLException {
        String productCode = rs.getString("productCode");
        String productName = rs.getString("productName");
        String productDescription = rs.getString("productDescription");
        int quantityInStock = rs.getInt("quantityInStock");
        double mrsp = rs.getDouble("mrsp");

        return new Product(productCode, productName, productDescription, quantityInStock, mrsp);
    }

    @Override
    public Product getProductByCode(String productCode) {
        Connection conn = connector.getConnection();
        Product product = null;

        try(PreparedStatement ps = conn.prepareStatement("SELECT * FROM products WHERE productCode = ?")) {
            ps.setString(1, productCode);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    product = mapProductRow(rs);
                }
            }catch(SQLException e){
                LOG.error("getProductByCode(): An issue occurred when running the query or processing " +
                        "the resultset. \nException: {}", e.getMessage());
                return null;
            }
        }catch(SQLException e){
            LOG.error("getProductByCode() - The SQL query could not be prepared. \nException: {}",
                    e.getMessage());
            return null;
        }
        return product;
    }

    static void main() {
        Connector connector = new MySqlConnector("lab_exam/properties/database.properties");
        ProductDao prodDao = new ProductDaoImpl(connector);

        Product realProd = prodDao.getProductByCode("S10_1678");
        System.out.println(realProd);

        Product notFound = prodDao.getProductByCode("asd");
        System.out.println(notFound);
    }
}
