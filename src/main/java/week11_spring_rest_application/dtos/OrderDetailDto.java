package week11_spring_rest_application.dtos;

public record OrderDetailDto(ProductDto product, int quantity, double price) {
}
