package week11_spring_rest_application.persistence;


import week11_spring_rest_application.entities.Customer;

public interface CustomerDao {
    Customer getCustomerByCustomerNumber(int customerNumber);
}
