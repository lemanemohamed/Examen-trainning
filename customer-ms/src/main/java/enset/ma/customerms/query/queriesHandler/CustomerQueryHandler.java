package enset.ma.customerms.query.queriesHandler;

import enset.ma.customerms.query.doa.CustomerRepo;
import enset.ma.customerms.query.dtos.CustomerResponseDTO;
import enset.ma.customerms.query.entities.Customer;
import enset.ma.customerms.query.queries.GetAllCustomersQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {

    private final CustomerRepo customerRepo;


    @QueryHandler
    public CustomerResponseDTO getAllCustomer(GetAllCustomersQuery getAllCustomersQuery) {
        return new CustomerResponseDTO(customerRepo.findAll());
    }
}
