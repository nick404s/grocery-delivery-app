package cs6310.group40.groceryexpress.application.system;

import cs6310.group40.groceryexpress.application.common.CommandResult;
import cs6310.group40.groceryexpress.application.customers.CustomerRepository;
import cs6310.group40.groceryexpress.application.environment.TimeInfoProvider;
import cs6310.group40.groceryexpress.application.pilots.PilotRepository;
import cs6310.group40.groceryexpress.application.stores.StoreRepository;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import cs6310.group40.groceryexpress.domain.Store;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SystemService {
    private final StoreRepository storeRepository;
    private final TimeInfoProvider timeInfoProvider;
    private final CustomerRepository customerRepository;
    private final PilotRepository pilotRepository;

    @Autowired
    public SystemService(final StoreRepository storeRepository,
                         final TimeInfoProvider timeInfoProvider,
                         final CustomerRepository customerRepository,
                         final PilotRepository pilotRepository) {
        this.storeRepository = storeRepository;
        this.timeInfoProvider = timeInfoProvider;
        this.customerRepository = customerRepository;
        this.pilotRepository = pilotRepository;
    }

    public CommandResult advanceHours(final int amount) {
        timeInfoProvider.advanceHours(amount);

        final var timeInfo = timeInfoProvider.getInfo();
        final var stores = storeRepository.getAll();

        stores.forEach(store -> store.updateOnTimeChange(timeInfo, amount));

        return CommandResult.OkChange();
    }

    public CommandResult displayEfficiency() {
        final var stores = storeRepository.getAll();
        final var storesEfficiencyResult = Utilities.composeStringFromList(stores, Store::getEfficiency);
        return CommandResult.OkDisplay(storesEfficiencyResult);
    }

    public CommandResult resetRepositories() {
        storeRepository.reset();
        customerRepository.reset();
        pilotRepository.reset();
        return CommandResult.OkChange();
    }
}
