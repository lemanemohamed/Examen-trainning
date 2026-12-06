package enset.ma.inventoryms.query.controllers;

import enset.ma.inventoryms.query.dtos.Categorydto;
import enset.ma.inventoryms.query.dtos.Productdto;
import enset.ma.inventoryms.query.queries.GetAllCategory;
import enset.ma.inventoryms.query.queries.GetAllProduct;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory-service/")
public class ProductqueryController {
    private final QueryGateway queryGateway;

    @GetMapping("/products")
    public CompletableFuture<Productdto>  getallproduct(){
        CompletableFuture<Productdto> query = queryGateway.query(new GetAllProduct(), Productdto.class);
        return query;
    };
}
