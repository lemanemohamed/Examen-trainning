package enset.ma.inventoryms.query.controllers;

import enset.ma.inventoryms.query.dtos.Categorydto;
import enset.ma.inventoryms.query.queries.GetAllCategory;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory-service/")
public class CategoryqueryContrller {
    private final QueryGateway queryGateway;

    @GetMapping("/categories")
    public CompletableFuture<Categorydto> getallcategory(){
        CompletableFuture<Categorydto> query = queryGateway.query(new GetAllCategory(), Categorydto.class);
        return query;
    };
}
