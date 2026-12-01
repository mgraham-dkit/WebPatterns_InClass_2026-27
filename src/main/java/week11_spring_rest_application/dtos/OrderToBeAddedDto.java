package week11_spring_rest_application.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record OrderToBeAddedDto(int orderNumber, int customerNumber, LocalDateTime requiredDate, String comments,
                                List<OrderDetailDto> items) {
}
