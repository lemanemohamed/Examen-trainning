package enset.ma.customerms.query.controller;

import enset.ma.customerms.query.dtos.CustomerResponseDTO;
import enset.ma.customerms.query.entities.Customer;
import enset.ma.customerms.query.queries.GetAllCustomersQuery;
import io.axoniq.axonserver.connector.query.QueryHandler;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerQweryController {
    private final QueryGateway queryGateway;

    @GetMapping("")
    public CompletableFuture<CustomerResponseDTO> getall(){
        CompletableFuture<CustomerResponseDTO> query = queryGateway.query(new GetAllCustomersQuery(), CustomerResponseDTO.class);
        return  query;
    }

}
