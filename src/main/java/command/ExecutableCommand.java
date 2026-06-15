package command;

import interf.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ExecutableCommand implements Command {
    @Override
    public int execute(String[] args) {
        try {
            Process process = new ProcessBuilder(args).start();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            process.waitFor();
        } catch (Exception e) {
            System.out.println("Error Executable Command: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return 0;
    }
}
