package enset.ma.inventoryms.event;

import enset.ma.inventoryms.query.entities.Category;

public record CreateProductEvent(String id, String name, double price, long quantity, String categoryID) {
}
