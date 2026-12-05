package enset.ma.customerms.command.comands;

import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CommandCreatCustomer(@TargetAggregateIdentifier String id, String name, String adresse, String email, String tel) {
}
