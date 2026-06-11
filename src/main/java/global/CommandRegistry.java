package global;

import interf.Command;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private Map<String, CommandFactory> COMMANDS = new HashMap<>();


    public void commandRegister(String name, CommandFactory commandFactory) {
        COMMANDS.put(name, commandFactory);
    }

    public Command getCommand(String name) {
        CommandFactory commandFactory = COMMANDS.get(name);
        if (commandFactory != null) {
            return commandFactory.create();
        }
        return null;
    }

    public boolean isBuiltin(String name) {
        return COMMANDS.containsKey(name);
    }

    public Collection<String> getBuiltinName() {
        return COMMANDS.keySet();
    }

    @FunctionalInterface
    public interface CommandFactory {
        Command create();
    }
}
