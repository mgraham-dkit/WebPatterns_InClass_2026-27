package solutions.lab_exam.persistence;

import solutions.lab_exam.entities.Product;

public interface ProductDao {
    Product getProductByCode(String productCode);
}
