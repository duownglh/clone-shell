import implement.Builtin;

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
            else if (fw.startsWith("echo")) System.out.println(rem);
            else if (fw.startsWith("type")) System.out.println(b.readType(rem));
            else System.out.println(input + ": command not found");

        }
    }
}