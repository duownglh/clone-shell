import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("$ ");
            String input = scanner.nextLine(),
                    fw = input.indexOf(" ") == -1 ? input : input.substring(0, input.indexOf(" ")),
                    rem = input.indexOf(" ") == -1 ? "" : input.substring(input.indexOf(' ') + 1);
            if (fw.equals("exit")) System.exit(0);
            else if (fw.equals("echo")) System.out.println(rem);
            else if (fw.equals("type")) {
                if (rem.equals("echo") || rem.equals("type") || rem.equals("exit")) {
                    System.out.println(rem + " is a shell builtin");
                } else {
                    System.out.println(rem + ": not found");
                }
            } else System.out.println(fw + ": command not found");
        }
    }
}