package solutions.lab_exam.dtos;

public record OrderLineDto(int orderNumber, String productName, int quantityOrdered,
                           double priceEach, int orderLineNumber) {
}
