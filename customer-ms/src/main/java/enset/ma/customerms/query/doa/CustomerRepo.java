package enset.ma.customerms.query.doa;

import enset.ma.customerms.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer,String> {
}
