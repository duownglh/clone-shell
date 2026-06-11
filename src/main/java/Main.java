import global.CommandBootstrap;
import global.CommandRegistry;
import interf.Command;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage

        CommandRegistry registry = new CommandRegistry();
        CommandBootstrap.registry(registry);

        while (true) {
            System.out.print("$ ");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            String[] tokens =  input.split(" ");
            String command = tokens[0];

            if (registry.isBuiltin(command)) {
                Command c = registry.getCommand(command);
                if (c != null) {
                    c.execute(tokens);
                }
            }
            else {
                System.out.println(command + ": command not found");
            }
        }

    }
}