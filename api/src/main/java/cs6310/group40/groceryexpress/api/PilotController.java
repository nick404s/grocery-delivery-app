package cs6310.group40.groceryexpress.api;

import cs6310.group40.groceryexpress.application.pilots.PilotService;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/pilot", produces = "text/plain")
public class PilotController {
    private final PilotService pilotService;

    @Autowired
    public PilotController(final PilotService pilotService) {
        this.pilotService = pilotService;
    }

    @RequestMapping(value = "/make-pilot", method = RequestMethod.POST)
    public ResponseEntity<String> makePilot(
            @RequestParam final String account,
            @RequestParam final String firstName,
            @RequestParam final String lastName,
            @RequestParam final String phone,
            @RequestParam final String taxId,
            @RequestParam final String licenseId,
            @RequestParam final int experienceLevel
    ) {
        final var result = pilotService.makePilot(account, firstName, lastName, phone, taxId, licenseId, experienceLevel);
        return Utilities.commandResultToResponse(result);
    }

    @RequestMapping(value = "/display-pilots", method = RequestMethod.GET)
    public ResponseEntity<String>displayPilots() {
        final var result = pilotService.displayPilots();
        return Utilities.commandResultToResponse(result);
    }
}
