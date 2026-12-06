package enset.ma.inventoryms.query.eventhandlers;

import enset.ma.inventoryms.event.CreateCommandCategoryEvent;
import enset.ma.inventoryms.event.CreateProductEvent;
import enset.ma.inventoryms.query.dao.CategoryRepo;
import enset.ma.inventoryms.query.dao.Productrepo;
import enset.ma.inventoryms.query.entities.Category;
import enset.ma.inventoryms.query.entities.Product;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductEventHandler {
    private final Productrepo productrepo;
    private final CategoryRepo categoryRepo;
    @EventHandler
    public void createProduct(CreateProductEvent createProductEvent){
        Category category=categoryRepo.findById(createProductEvent.categoryID()).get();
        Product product=new Product(
                createProductEvent.id(),
                createProductEvent.name(),
                createProductEvent.price(),
                createProductEvent.quantity(),
                category
        );
        productrepo.save(product);
    }
}
