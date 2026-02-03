package cs6310.group40.groceryexpress.application.customers;

import cs6310.group40.groceryexpress.application.common.CommandResult;
import cs6310.group40.groceryexpress.application.environment.CoordinateService;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import cs6310.group40.groceryexpress.domain.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CoordinateService coordinateService;

    @Autowired
    public CustomerService(final CustomerRepository customerRepository,
                           final CoordinateService coordinateService) {
        this.customerRepository = customerRepository;
        this.coordinateService = coordinateService;
    }

    public CommandResult displayCustomers() {
        final var customers = customerRepository.getAll();
        final var customersDisplayResult = Utilities.composeStringFromList(customers, Customer::toString);

        return CommandResult.OkDisplay(customersDisplayResult);
    }

    public CommandResult makeCustomer(final String account, final String firstName, final String lastName,
                                      final String phone, final int rating, final int credit) {
        if (customerRepository.existsByAccount(account)) {
            return CommandResult.Error("customer_identifier_already_exists");
        }

        final var coords = coordinateService.getNextCoordinates();
        final var customer = new Customer(
                account, firstName, lastName,
                phone, rating, credit,
                coords.getKey(), coords.getValue());
        customerRepository.add(account, customer);

        return CommandResult.OkChange();
    }
}
