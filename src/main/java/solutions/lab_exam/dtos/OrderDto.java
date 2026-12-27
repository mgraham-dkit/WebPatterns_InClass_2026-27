package solutions.lab_exam.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto(int orderNumber, LocalDateTime orderDate, int userId, List<OrderLineDto> orderLines) {
}
