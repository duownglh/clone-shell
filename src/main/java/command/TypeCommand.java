package command;

import global.CommandBootstrap;
import global.CommandRegistry;
import global.PathDirection;
import interf.Command;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Collectors;

public class TypeCommand implements Command {
    CommandRegistry commandRegistry = new CommandRegistry();

    @Override
    public int execute(String[] args) {
        CommandBootstrap.registry(commandRegistry);
        String res = Arrays.stream(args).skip(1).collect(Collectors.joining(" "));

        if (commandRegistry.isBuiltin(res)) {
            System.out.println(res + " is a shell builtin");
        } else {
            for (String path : PathDirection.PATHS) {
                File file = new File(path, res);
                if (file.exists() || file.canExecute()) {
                    System.out.println(res + " is " + file.getAbsolutePath());
                    return 0;
                }
            }
            System.out.println(res + ": not found");
        }
        return 0;
    }
}
