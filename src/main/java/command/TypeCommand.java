package command;

import global.CommandBootstrap;
import global.CommandRegistry;
import global.PathDirection;
import interf.Command;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
                Path filePath = Paths.get(path, res);
                if (Files.exists(filePath) && Files.isExecutable(filePath)) {
                    System.out.println(res + " is " + filePath.toAbsolutePath());
                    return 0;
                }
            }
            System.out.println(res + ": not found");
        }
        return 0;
    }
}
