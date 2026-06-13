import global.CommandBootstrap;
import global.CommandName;
import global.CommandRegistry;
import interf.Command;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.impl.DefaultParser;
import org.jline.reader.impl.completer.StringsCompleter;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage

        CommandRegistry registry = new CommandRegistry();
        CommandBootstrap.registry(registry);
        CommandName commandName  = new CommandName();

        Terminal terminal = TerminalBuilder.builder().system(true).build();
        DefaultParser parser = new DefaultParser();
        parser.setEscapeChars(null);

        String [] commandNames = registry.getBuiltinName().toArray(new String[0]);
//        System.out.println("Command names: " + Arrays.toString(commandNames));
        StringsCompleter stringsCompleter = new StringsCompleter(commandNames);

        LineReader reader = LineReaderBuilder.builder()
                .terminal(terminal)
                .completer(stringsCompleter)
                .parser(parser)
                .build();

//        System.out.println("Terminal: " + terminal.getClass().getName());
//        System.out.println("Completer: " + reader.getClass().getName());

        String prompt = "$ ";

        while (true) {
            String input = reader.readLine(prompt);

            if (input == null || input.trim().isEmpty()) {
                continue;
            }

            String[] tokens =  input.trim().split("\\s+");
            String command = tokens[0];

            // DEBUG: Print what we received
//            System.out.println("[DEBUG] Input: '" + input + "'");
//            System.out.println("[DEBUG] Tokens: " + Arrays.toString(tokens));
//            System.out.println("[DEBUG] Command: '" + command + "'");
//            System.out.println("[DEBUG] Is builtin: " + registry.isBuiltin(command));

            if (registry.isBuiltin(command)) {
                Command c = registry.getCommand(command);
                if (c != null) {
                    c.execute(tokens);
                }
            }
            else if (registry.readProcess(command) != null) {
                Process process = new ProcessBuilder(tokens).start();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    System.out.println(line);
                }
                process.waitFor();
            }
            else {
                System.out.println(command + ": command not found");
            }
        }
    }
}