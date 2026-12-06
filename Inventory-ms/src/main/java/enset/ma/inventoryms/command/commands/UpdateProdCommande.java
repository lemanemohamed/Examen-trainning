package enset.ma.inventoryms.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateProdCommande(@TargetAggregateIdentifier String id, String name, double price, long quantity) {
}
