package enset.ma.inventoryms.command.aggregate;

import com.google.api.SystemParameterRuleOrBuilder;
import enset.ma.inventoryms.command.commands.CreateProdCommande;
import enset.ma.inventoryms.command.commands.DeleteProdCommande;
import enset.ma.inventoryms.command.commands.UpdateProdCommande;
import enset.ma.inventoryms.event.CreateProductEvent;
import enset.ma.inventoryms.event.DeleteProdEvent;
import enset.ma.inventoryms.event.UpdateProdEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class ProductAgregate {
    @AggregateIdentifier
    private String productId;
    @CommandHandler
    public ProductAgregate(CreateProdCommande createProdCommande){
        AggregateLifecycle.apply(new CreateProductEvent(
                createProdCommande.id(),
                createProdCommande.name(),
                createProdCommande.price(),
                createProdCommande.quantity(),
                createProdCommande.categoryId()
        ));
    }
    @EventSourcingHandler
    public void hanlercreateProdEvent(CreateProductEvent createProductEvent){
        productId=createProductEvent.id();
    }
    @CommandHandler
    public void updateprod(UpdateProdCommande updateProdCommande){
        AggregateLifecycle.apply(new UpdateProdEvent(
                updateProdCommande.id(),
                updateProdCommande.name(),
                updateProdCommande.price(),
                updateProdCommande.quantity()
        ));
    }
    @EventSourcingHandler
    public void hanlerupdateProdEvent(UpdateProdEvent updateProductEvent){
        productId=updateProductEvent.id();
    }
    @CommandHandler
    public void deleteprod(DeleteProdCommande deleteProdCommande){
        AggregateLifecycle.apply(new DeleteProdEvent(deleteProdCommande.productId()));
    }
    @EventSourcingHandler
    public void hanlerdeleteProdEvent(DeleteProdEvent deleteProdEvent ){
    }

}
