package enset.ma.inventoryms.query.dao;

import enset.ma.inventoryms.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Productrepo extends JpaRepository<Product,String> {
}
