package enset.ma.inventoryms.command.controllers;

import enset.ma.inventoryms.command.commands.CreateCategoryCommand;
import enset.ma.inventoryms.command.dtos.Categorydto;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory-ms/category")
public class CategorycommandController {
    private final CommandGateway commandGateway;
    @PostMapping("/create")
    public CompletableFuture<String>  createcategory(@RequestBody Categorydto categorydto){
        CompletableFuture<String> send = commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(),
                categorydto.name(),
                categorydto.desc()
        ));
        return send;
    }

}
