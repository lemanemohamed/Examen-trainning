package enset.ma.inventoryms.command.dtos;

import enset.ma.inventoryms.query.entities.Category;

public record ProductDto(String name,double price,long quantity,String categoryid) {
}
