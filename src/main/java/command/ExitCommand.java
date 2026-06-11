package command;

import interf.Command;

public class ExitCommand implements Command {
    @Override
    public int execute(String[] args) {
        System.exit(0);
        return 0;
    }
}
