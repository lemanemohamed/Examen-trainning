package enset.ma.inventoryms.query.queryhandler;

import enset.ma.inventoryms.query.dao.CategoryRepo;
import enset.ma.inventoryms.query.dtos.Categorydto;
import enset.ma.inventoryms.query.queries.GetAllCategory;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryQueryHandler {
    private final CategoryRepo categoryRepo;

    @QueryHandler
    public Categorydto getcategories(GetAllCategory getAllCategory){
        return new Categorydto(categoryRepo.findAll());
    }
}
