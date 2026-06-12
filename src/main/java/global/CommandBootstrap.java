package global;

import command.*;

public class CommandBootstrap {
    public static void registry (CommandRegistry registry) {
        registry.commandRegister("echo", EchoCommand::new);
        registry.commandRegister("exit", ExitCommand::new);
        registry.commandRegister("type", TypeCommand::new);
        registry.commandRegister("pwd", PwdCommand::new);
        registry.commandRegister("cd", CdCommand::new);
    }
}
