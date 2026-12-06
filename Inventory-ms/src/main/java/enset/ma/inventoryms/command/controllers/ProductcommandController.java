package enset.ma.inventoryms.command.controllers;

import enset.ma.inventoryms.command.commands.CreateProdCommande;
import enset.ma.inventoryms.command.commands.DeleteProdCommande;
import enset.ma.inventoryms.command.commands.UpdateProdCommande;
import enset.ma.inventoryms.command.dtos.ProductDto;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory-ms/product")
public class ProductcommandController {
    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String>  createproduct(ProductDto productDto){
        CompletableFuture<String> send = commandGateway.send(new CreateProdCommande(
                UUID.randomUUID().toString(),
                productDto.name(),
                productDto.price(),
                productDto.quantity(),
                productDto.categoryid()
        ));
        return send;
    }
    @PutMapping("/update/{id}")
    public CompletableFuture<String>  updateproduct(ProductDto productDto, @RequestParam String id){
        CompletableFuture<String> send = commandGateway.send(new UpdateProdCommande(
                id,
                productDto.name(),
                productDto.price(),
                productDto.quantity()
        ));
        return send;
    }
    @DeleteMapping("/delete")
    public CompletableFuture<String>deleteproduct(@RequestParam String id){
        CompletableFuture<String> send = commandGateway.send(new DeleteProdCommande(id));
        return send;
    }
}

