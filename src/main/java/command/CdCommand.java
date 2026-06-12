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
        try {
            String absolutePath = args[1];
            Path checkPath = Paths.get(absolutePath).toAbsolutePath();
            VariablePath variablePath1 = VariablePath.getInstance();
//            System.out.println("path " + checkPath);
//            System.out.println("variable path " + variablePath1.getPath());
            if (!Files.isExecutable(checkPath)) {
                System.out.println("cd: " + absolutePath + ": No such file or directory");
            } else {
//                System.out.println("cd: " + absolutePath);
                variablePath1.setPath(absolutePath);
            }
        } catch (Exception e) {
            System.out.println("Error cd command: " + e.getMessage());
        }
        return 0;
    }
}
