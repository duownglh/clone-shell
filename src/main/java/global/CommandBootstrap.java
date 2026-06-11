package global;

import command.EchoCommand;
import command.ExitCommand;
import command.TypeCommand;

public class CommandBootstrap {
    public static void registry (CommandRegistry registry) {
        registry.commandRegister("echo", EchoCommand::new);
        registry.commandRegister("exit", ExitCommand::new);
        registry.commandRegister("type", TypeCommand::new);
    }
}
