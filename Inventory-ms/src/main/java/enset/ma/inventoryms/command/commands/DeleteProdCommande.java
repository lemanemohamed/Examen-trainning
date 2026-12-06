package enset.ma.inventoryms.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteProdCommande(@TargetAggregateIdentifier String productId) {
}
