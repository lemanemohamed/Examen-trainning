package enset.ma.inventoryms.query.queryhandler;

import enset.ma.inventoryms.query.dao.Productrepo;
import enset.ma.inventoryms.query.dtos.Productdto;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductQueryHandler {
    private final Productrepo productrepo;

    @QueryHandler
    public Productdto getproducts(){
        return new Productdto(productrepo.findAll());
    }
}
