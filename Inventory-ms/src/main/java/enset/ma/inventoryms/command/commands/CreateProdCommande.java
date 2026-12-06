package enset.ma.inventoryms.command.commands;

import enset.ma.inventoryms.query.entities.Category;

public record CreateProdCommande(String id, String name, double price, long quantity, Category category) {
}
