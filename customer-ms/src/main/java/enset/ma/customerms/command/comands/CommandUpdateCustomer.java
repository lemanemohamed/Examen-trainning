package enset.ma.customerms.command.comands;

import enset.ma.customerms.command.dtos.CreatCustomer;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CommandUpdateCustomer(@TargetAggregateIdentifier String customerid,String name ,String adresse,String email,String tel) {
}
