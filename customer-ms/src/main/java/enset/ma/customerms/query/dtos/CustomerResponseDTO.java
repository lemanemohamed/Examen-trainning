package enset.ma.customerms.query.dtos;

import enset.ma.customerms.query.entities.Customer;

import java.util.List;

public record CustomerResponseDTO(List<Customer> customers) {
}
