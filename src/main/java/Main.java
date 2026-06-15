import command.ExecutableCommand;
import global.CommandBootstrap;
import global.CommandCompleter;
import global.CommandName;
import global.CommandRegistry;
import interf.Command;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.impl.DefaultParser;
import org.jline.reader.impl.completer.StringsCompleter;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage

        CommandRegistry registry = new CommandRegistry();
        CommandBootstrap.registry(registry);

        Terminal terminal = TerminalBuilder.builder().system(true).build();
        DefaultParser parser = new DefaultParser();
        parser.setEscapeChars(null);

        CommandCompleter.ExecutableCompleter executableCompleter = new CommandCompleter.ExecutableCompleter(registry);

        String [] commandNames = registry.getBuiltinName().toArray(new String[0]);
        StringsCompleter stringsCompleter = new StringsCompleter(commandNames);

        LineReader reader = LineReaderBuilder.builder()
                .terminal(terminal)
                .completer(executableCompleter)
                .parser(parser)
                .build();

        String prompt = "$ ";

        while (true) {
            String input = reader.readLine(prompt);

            if (input == null || input.trim().isEmpty()) {
                continue;
            }

            String[] tokens =  input.trim().split("\\s+");
            String command = tokens[0];

            if (registry.isBuiltin(command)) {
                Command c = registry.getCommand(command);
                if (c != null) {
                    c.execute(tokens);
                }
            }
            else if (registry.readProcess(command) != null) {
                ExecutableCommand executableCommand = new ExecutableCommand();
                executableCommand.execute(tokens);
            }
            else {
                System.out.println(command + ": command not found");
            }
        }
    }
}