package global;

import interf.Command;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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

    public Set<String> getBuiltinName() {
        return COMMANDS.keySet();
    }

    @FunctionalInterface
    public interface CommandFactory {
        Command create();
    }

    public String readProcess(String res) {
        for (String path : PathDirection.PATHS) {
            Path p = Path.of(path, res);
            if (Files.isExecutable(p)) {
                return p.toString();
            }
        }
        return null;
    }
}
