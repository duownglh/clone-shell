import implement.Builtin;

import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner scanner = new Scanner(System.in);
        Builtin b = new Builtin();

        while (true) {
            System.out.print("$ ");

            String input = scanner.nextLine(),
                    fw = input.indexOf(" ") == -1 ? input : input.substring(0, input.indexOf(" ")),
                    rem = input.indexOf(" ") == -1 ? "" : input.substring(input.indexOf(' ') + 1);

            if (fw.equals("exit")) System.exit(0);
            else if (fw.equals("echo")) System.out.println(rem);
            else if (fw.equals("type")) System.out.println(b.readType(rem));
            else if (fw.equals("pwd")) System.out.println(Paths.get("").toAbsolutePath());
            else {
                String execute = b.readProcess(fw);
                if (execute != null) {
                    String[] commands = input.split(" ");
                    Process process = new ProcessBuilder(commands)
                            .inheritIO()
                            .start();

                    process.waitFor();
                }
                else System.out.println(input + ": command not found");
            }

        }
    }
}