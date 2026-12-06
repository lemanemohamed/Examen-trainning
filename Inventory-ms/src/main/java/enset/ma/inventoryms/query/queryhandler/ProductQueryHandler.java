package enset.ma.inventoryms.query.queryhandler;

import enset.ma.inventoryms.query.dao.Productrepo;
import enset.ma.inventoryms.query.dtos.Productdto;
import enset.ma.inventoryms.query.queries.GetAllProduct;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductQueryHandler {
    private final Productrepo productrepo;

    @QueryHandler
    public Productdto getProducts(GetAllProduct getAllProduct){
        return new Productdto(productrepo.findAll());
    }
}
