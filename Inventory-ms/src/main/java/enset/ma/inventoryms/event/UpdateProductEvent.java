package enset.ma.inventoryms.event;

public record UpdateProductEvent(String id, String name, double price, long quantity) {
}
