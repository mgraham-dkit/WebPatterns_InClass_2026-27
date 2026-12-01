package week11_spring_rest_application.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import week11_spring_rest_application.dtos.OrderDto;
import week11_spring_rest_application.dtos.OrderToBeAddedDto;
import week11_spring_rest_application.services.OrderService;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/orders/")
public class OrderController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    public static final int SUCCESS = 0;
    public static final int DUPLICATE_ENTRY_ERROR = 1;
    public static final int MISSING_COMPONENT_ERROR = 2;
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping(path="/{orderNumber}", produces="application/json")
    public OrderDto getOrder(@PathVariable int orderNumber){
        Optional<OrderDto> o = orderService.getOrder(orderNumber);
        if(o.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "entity not found"
            );
        }
        return o.get();
    }

    @GetMapping(path="/getCustomerOrders", produces="application/json")
    public List<OrderDto> getCustomerOrders(@RequestParam int customerNumber){
        List<OrderDto> orders = orderService.getOrdersForCustomer(customerNumber);
        if(orders == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "entity not found"
            );
        }
        return orders;
    }

    @PostMapping(path="/add", produces="application/json")
    public boolean addOrder(@RequestBody OrderToBeAddedDto orderToBeAdded){
        try {
            int status = orderService.placeOrder(orderToBeAdded);
            switch (status) {
                case SUCCESS -> {
                    return true;
                }
                case MISSING_COMPONENT_ERROR -> throw new ResponseStatusException(
                        HttpStatus.FAILED_DEPENDENCY, "Foreign key constraint failed."
                );
                case DUPLICATE_ENTRY_ERROR -> throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Order number already exists"
                );
                default -> throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR, "Database error occurred."
                );
            }
        }catch(IllegalArgumentException e){
            logger.error("Bad data supplied: {}", e.getMessage(), e);
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Illegal parameter supplied: " + e.getMessage()
            );
        }
    }
}
