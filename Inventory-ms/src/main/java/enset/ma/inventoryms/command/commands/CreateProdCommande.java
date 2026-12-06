package enset.ma.inventoryms.command.commands;

import enset.ma.inventoryms.query.entities.Category;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateProdCommande(@TargetAggregateIdentifier String id, String name, double price, long quantity, String categoryId) {
}
