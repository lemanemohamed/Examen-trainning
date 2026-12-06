package enset.ma.inventoryms.query.eventhandlers;

import enset.ma.inventoryms.event.CreateCommandCategoryEvent;
import enset.ma.inventoryms.query.dao.CategoryRepo;
import enset.ma.inventoryms.query.entities.Category;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryEventHandler {
    private final CategoryRepo categoryRepo;

    @EventHandler
    public void createCategory(CreateCommandCategoryEvent createCommandCategoryEvent){
        Category category=new Category(
                createCommandCategoryEvent.id(),
                createCommandCategoryEvent.name(),
                createCommandCategoryEvent.desc()
        );
        categoryRepo.save(category);
    }

}
