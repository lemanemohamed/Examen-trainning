package enset.ma.inventoryms.command.aggregate;

import enset.ma.inventoryms.command.commands.CreateCategoryCommand;
import enset.ma.inventoryms.event.CreateCommandCategoryEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class CategoryAggregate {
    @AggregateIdentifier
    private String categorId;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand createCategoryCommand){
        AggregateLifecycle.apply(new CreateCommandCategoryEvent(
                createCategoryCommand.id(),
                createCategoryCommand.name(),
                createCategoryCommand.desc()
        ));
    }
    @EventSourcingHandler
    public void handelcreatecategorycommand(CreateCommandCategoryEvent createCommandCategoryEvent){
        categorId=createCommandCategoryEvent.id();
    }

}
