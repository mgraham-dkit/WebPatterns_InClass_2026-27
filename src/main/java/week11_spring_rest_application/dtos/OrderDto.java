package week11_spring_rest_application.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto(int orderNumber, String customerName, LocalDateTime orderDate, String status,
                       List<OrderDetailDto> items) {
}
