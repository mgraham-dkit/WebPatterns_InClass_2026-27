package solutions.lab_exam.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public record Order(int orderNumber, int userId, LocalDateTime orderDate) {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("d/M/y, H:m");

    public String getFormattedOrderDate(){
        if(orderDate == null){
            return null;
        }

        return FORMATTER.format(orderDate);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Order order = (Order) o;
        return userId == order.userId && orderNumber == order.orderNumber && Objects.equals(orderDate, order.orderDate);
    }

    @Override
    public int hashCode() {
        int result = orderNumber;
        result = 31 * result + userId;
        result = 31 * result + Objects.hashCode(orderDate);
        return result;
    }
}
