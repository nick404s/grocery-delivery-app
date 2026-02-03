package cs6310.group40.groceryexpress.api;

import cs6310.group40.groceryexpress.application.system.SystemService;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/system", produces = "text/plain")
public final class SystemController {
    private final SystemService systemService;

    @Autowired
    public SystemController(final SystemService systemService) {
        this.systemService = systemService;
    }

    @RequestMapping(value = "/advance-hours", method = RequestMethod.POST)
    public ResponseEntity<String> advanceHours(@RequestParam final int amount) {
        final var result = systemService.advanceHours(amount);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-efficiency", method = RequestMethod.GET)
    public ResponseEntity<String>displayEfficiency() {
        final var result = systemService.displayEfficiency();
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/reset-repositories", method = RequestMethod.GET)
    public ResponseEntity<String>resetRepositories() {
        final var result = systemService.resetRepositories();
        return Utilities.commandResultToResponse(result);
    }
}
