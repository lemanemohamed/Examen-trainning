package enset.ma.customerms.events;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerEvent(@TargetAggregateIdentifier String customerid) {
}
