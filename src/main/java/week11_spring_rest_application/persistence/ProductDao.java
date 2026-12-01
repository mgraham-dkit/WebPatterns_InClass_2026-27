package week11_spring_rest_application.persistence;


import week11_spring_rest_application.entities.Product;

import java.util.List;

public interface ProductDao {
    Product getProductByProductCode(String productCode);
    List<Product> getAllProductsContainingKeyword(String keyword);
    Product deleteProductByCode(String code);
    boolean addProduct(Product p);
}
