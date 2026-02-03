package cs6310.group40.groceryexpress.application.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommandResult {
    private static final Logger logger = LoggerFactory.getLogger("CommandResult");
    private final String message;
    private final boolean isError;

    private CommandResult(final String message, final boolean isError) {
        this.message = message;
        this.isError = isError;
        if(isError){
            logger.info(message);
        }
    }

    public static CommandResult Error(final String message) {
        return new CommandResult(String.format("ERROR:%s", message), true);
    }

    public static CommandResult OkChange() {
        return new CommandResult("OK:change_completed", false);
    }

    public static CommandResult OkChange(final String message) {
        return new CommandResult(String.format("OK:%s", message), false);
    }

    public static CommandResult OkDisplay(final String message) {
        if (message.isBlank()) {
            return new CommandResult("OK:display_completed", false);
        }

        final String builder = message + "\n" +
                "OK:display_completed";

        return new CommandResult(builder, false);
    }

    public String getMessage() {
        return message;
    }

    public boolean isError() {
        return isError;
    }
}
