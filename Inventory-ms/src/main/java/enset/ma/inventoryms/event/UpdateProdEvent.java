package enset.ma.inventoryms.event;

public record UpdateProdEvent(String id, String name, double price, long quantity) {
}
