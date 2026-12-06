package enset.ma.inventoryms.query.dao;

import enset.ma.inventoryms.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category,String> {
}
