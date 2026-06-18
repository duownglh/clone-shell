package command;

import global.PathDirection;
import global.VariablePath;
import interf.Command;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CdCommand implements Command {


    public CdCommand() {
    }

    @Override
    public int execute(String[] args) {
        if (args.length == 1) {
            return 0;
        }
        try {
            String absolutePath = args[1];
            VariablePath variablePath1 = VariablePath.getInstance();
            //Create new path
            Path newPath;

            //Check path is absolute -> return
            if (Paths.get(absolutePath).isAbsolute()) {
                newPath = Paths.get(absolutePath).toAbsolutePath();
            }
            //Check character ~ return environment Home
            else if (absolutePath.equals("~")) {
                newPath = Paths.get(System.getenv("HOME"));
            }
            //Check path is relative -> return
            else {
                String currentDir = variablePath1.getPath();
                newPath = Paths.get(currentDir, absolutePath).toAbsolutePath();
            }
            //Follow ./ and ../
            newPath = newPath.normalize();

            //Check path exist and can execute
            if (!Files.isExecutable(newPath) || !Files.exists(newPath)) {
                System.out.println("cd: " + absolutePath + ": No such file or directory");
            }
            variablePath1.setPath(newPath.toString());
        } catch (Exception e) {
            System.out.println("Error cd command: " + e.getMessage());
        }
        return 0;
    }
}
