package solutions.lab_exam.entities;

import java.util.Objects;

public record OrderLine (int orderNumber, String productCode, int quantityOrdered, double priceEach,
                         int orderLineNumber){

    public boolean deepEquals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        OrderLine orderLine = (OrderLine) o;
        return orderNumber == orderLine.orderNumber && Double.compare(priceEach, orderLine.priceEach) == 0 && quantityOrdered == orderLine.quantityOrdered && orderLineNumber == orderLine.orderLineNumber && Objects.equals(productCode, orderLine.productCode);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        OrderLine orderLine = (OrderLine) o;
        return orderNumber == orderLine.orderNumber;
    }

    @Override
    public int hashCode() {
        return orderNumber;
    }
}
