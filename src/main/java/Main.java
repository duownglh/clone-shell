import global.CommandBootstrap;
import global.CommandRegistry;
import interf.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage

        Scanner scanner = new Scanner(System.in);

        CommandRegistry registry = new CommandRegistry();
        CommandBootstrap.registry(registry);

        while (true) {
            System.out.print("$ ");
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
            else if (registry.readProcess(command) != null) {
//                tokens[0] = registry.readProcess(command);
                Process process = new ProcessBuilder(tokens).start();
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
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