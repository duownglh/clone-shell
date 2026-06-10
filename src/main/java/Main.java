import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        System.out.print("$ ");
        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();
        System.out.println(command + ": command not found");

        while (true) {
            System.out.print("$ ");
            String command_next_to = scanner.nextLine();
            if (command_next_to.equals("exit")) {
                scanner.close();
                break;
            }
            System.out.println(command_next_to + ": command not found");
        }
    }
}
