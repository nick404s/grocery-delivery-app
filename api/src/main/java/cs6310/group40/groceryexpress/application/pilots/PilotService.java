package cs6310.group40.groceryexpress.application.pilots;

import cs6310.group40.groceryexpress.application.common.CommandResult;
import cs6310.group40.groceryexpress.crosscutting.Utilities;
import cs6310.group40.groceryexpress.domain.Pilot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PilotService {

    private final PilotRepository pilotRepository;

    @Autowired
    public PilotService(final PilotRepository pilotRepository) {
        this.pilotRepository = pilotRepository;
    }

    public CommandResult makePilot(final String account, final String firstName,
                                   final String lastName, final String phone,
                                   final String taxId, final String licenseId,
                                   final int experienceLevel) {
        if (pilotRepository.existsByAccount(account)) {
            return CommandResult.Error("pilot_identifier_already_exists");
        }

        if (pilotRepository.existsByLicenseId(licenseId)) {
            return CommandResult.Error("pilot_license_already_exists");
        }

        final var pilot = new Pilot(
                account, firstName,
                lastName, phone,
                taxId, licenseId, experienceLevel);
        pilotRepository.add(account, pilot);

        return CommandResult.OkChange();
    }

    public CommandResult displayPilots() {
        final var pilots = pilotRepository.getAll();
        final var pilotsDisplayResult = Utilities.composeStringFromList(pilots, Pilot::toString);

        return CommandResult.OkDisplay(pilotsDisplayResult);
    }
}
