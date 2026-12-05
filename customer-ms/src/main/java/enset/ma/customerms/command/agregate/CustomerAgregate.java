package enset.ma.customerms.command.agregate;

import enset.ma.customerms.command.comands.CommandCreatCustomer;
import enset.ma.customerms.command.comands.CommandUpdateCustomer;
import enset.ma.customerms.command.comands.DeleteCustomerCommand;
import enset.ma.customerms.events.CreatCustomerEvent;
import enset.ma.customerms.events.DeleteCustomerEvent;
import enset.ma.customerms.events.UpdateCustomerEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class CustomerAgregate {
    @AggregateIdentifier
    private String customerid;

    @CommandHandler
    public CustomerAgregate(CommandCreatCustomer commandCreatCustomer) {
        AggregateLifecycle.apply(new CreatCustomerEvent(
                commandCreatCustomer.id(),
                commandCreatCustomer.name(),
                commandCreatCustomer.adresse(),
                commandCreatCustomer.email(),
                commandCreatCustomer.tel()
        ));
    }
    @EventSourcingHandler
    public void handlCustomerCreateEvent(CreatCustomerEvent creatCustomerEvent){
        customerid=creatCustomerEvent.id();

    }
    @CommandHandler
    public void updatecustomerEvent(CommandUpdateCustomer commandUpdateCustomer){
        AggregateLifecycle.apply(new UpdateCustomerEvent(
                commandUpdateCustomer.customerid(),
                commandUpdateCustomer.name(),
                commandUpdateCustomer.adresse(),
                commandUpdateCustomer.email(),
                commandUpdateCustomer.tel()
        ));
    }
    @EventSourcingHandler
    public void handlUpdateCustomerEvent(UpdateCustomerEvent updateCustomerEvent){
        customerid=updateCustomerEvent.id();
    }
    @CommandHandler
    public void deletecustomer(DeleteCustomerCommand deleteCustomerCommand){
        AggregateLifecycle.apply(new DeleteCustomerEvent(
                deleteCustomerCommand.customerId()
        ));
    }
}
