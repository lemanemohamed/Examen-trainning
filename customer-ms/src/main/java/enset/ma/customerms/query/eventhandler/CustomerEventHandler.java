package enset.ma.customerms.query.eventhandler;

import enset.ma.customerms.events.CreatCustomerEvent;
import enset.ma.customerms.query.doa.CustomerRepo;
import enset.ma.customerms.query.entities.Customer;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerEventHandler {
    private final CustomerRepo customerRepo;

    @EventHandler
    public void createcustomerevent(CreatCustomerEvent creatCustomerEvent){
        customerRepo.save(new Customer(
                creatCustomerEvent.id(),
                creatCustomerEvent.name(),
                creatCustomerEvent.address(),
                creatCustomerEvent.email(),
                creatCustomerEvent.tel()
                ));
    }
}
