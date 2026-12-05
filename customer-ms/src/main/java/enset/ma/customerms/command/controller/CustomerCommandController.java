package enset.ma.customerms.command.controller;

import enset.ma.customerms.command.comands.CommandCreatCustomer;
import enset.ma.customerms.command.comands.CommandUpdateCustomer;
import enset.ma.customerms.command.comands.DeleteCustomerCommand;
import enset.ma.customerms.command.dtos.CreatCustomer;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customer/command")
@RequiredArgsConstructor
public class CustomerCommandController {
    private final CommandGateway commandGateway;

    @PostMapping("/createcustomer")
    public CompletableFuture<String> createCustomer(@RequestBody CreatCustomer creatCustomer){
        CompletableFuture<String> send = commandGateway.send(new CommandCreatCustomer(
                UUID.randomUUID().toString(),
                creatCustomer.name(),
                creatCustomer.adresse(),
                creatCustomer.email(),
                creatCustomer.tel()
        ));
        return send;

    }
    @PutMapping("/updatecustomer")
    public CompletableFuture<String> updateCustomer(@RequestBody CreatCustomer creatCustomer,String id){
        CompletableFuture<String> send = commandGateway.send(new CommandUpdateCustomer(
                id,
                creatCustomer.name(),
                creatCustomer.adresse(),
                creatCustomer.email(),
                creatCustomer.tel()
        ));
        return send;

    }
    @DeleteMapping("/delete/{id}")
    public CompletableFuture<String>  deletecustomer(@PathVariable String customerid){
        CompletableFuture<String> send = commandGateway.send(new DeleteCustomerCommand(
                customerid
        ));
        return send;
    }
}
