package command;

import global.VariablePath;
import interf.Command;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PwdCommand implements Command {


    public PwdCommand() {
    }

    @Override
    public int execute(String[] args) {
        VariablePath variablePath = VariablePath.getInstance();
        System.out.println(Paths.get(variablePath.getPath()).toAbsolutePath());
        return 0;
    }
}
