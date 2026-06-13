package global;

import command.*;

public class CommandBootstrap {
    public static void registry (CommandRegistry registry) {
        CommandName commandName = new CommandName();
        registry.commandRegister(commandName.ECHO, EchoCommand::new);
        registry.commandRegister(commandName.EXIT, ExitCommand::new);
        registry.commandRegister(commandName.TYPE, TypeCommand::new);
        registry.commandRegister(commandName.PWD, PwdCommand::new);
        registry.commandRegister(commandName.CD, CdCommand::new);
    }
}
