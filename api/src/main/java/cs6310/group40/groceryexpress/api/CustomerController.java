package cs6310.group40.groceryexpress.api;

import cs6310.group40.groceryexpress.application.customers.CustomerService;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/customer", produces = "text/plain")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(final CustomerService customerService) {
        this.customerService = customerService;
    }

    @RequestMapping(value = "/make-customer", method = RequestMethod.POST)
    public ResponseEntity<String> makeCustomer(@RequestParam final String account,
                                               @RequestParam final String firstName,
                                               @RequestParam final String lastName,
                                               @RequestParam final String phone,
                                               @RequestParam final int rating,
                                               @RequestParam final int credit) {
        final var result = customerService.makeCustomer(account, firstName, lastName, phone, rating, credit);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-customers", method = RequestMethod.GET)
    public ResponseEntity<String>displayCustomers() {
        final var result = customerService.displayCustomers();
        return Utilities.commandResultToResponse(result);
    }
}
