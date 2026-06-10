import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("$ ");
            String input = scanner.nextLine();
            if (input.equals(Builtin.exit.name())) {
                scanner.close();
                break;
            } else if (input.startsWith(Builtin.echo.name())) {
                System.out.println(input.substring(5));
            } else if (input.startsWith(Builtin.type.name())) {
                for (Builtin builtin : Builtin.values()) {
                    if (builtin.name().equals(input.substring(5))) {
                        System.out.println(builtin.name() + " is a shell builtin");
                    } else {
                        System.out.println(builtin.name() + ": not found");
                    }
                }
            } else {
                System.out.println(input + ": command not found");
            }
        }
    }
}
