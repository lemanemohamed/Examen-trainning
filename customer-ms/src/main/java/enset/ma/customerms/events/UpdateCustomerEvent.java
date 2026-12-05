package enset.ma.customerms.events;

public record UpdateCustomerEvent(String id, String name, String address, String email, String tel) {
}
