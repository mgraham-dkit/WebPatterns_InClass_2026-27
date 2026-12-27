package solutions.lab_exam.entities;

import java.util.Objects;

public record Product(String productCode, String productName, String productDescription, int quantityInStock,
                      double mrsp) {

    public boolean deepEquals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return Double.compare(mrsp, product.mrsp) == 0 && quantityInStock == product.quantityInStock && Objects.equals(productCode, product.productCode) && Objects.equals(productName, product.productName) && Objects.equals(productDescription, product.productDescription);
    }

    @Override
    public int hashCode() {
        return productCode.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return productCode.equals(product.productCode);
    }

}
