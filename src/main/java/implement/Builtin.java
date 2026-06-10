package implement;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class Builtin {
    private final String[] types = {"echo", "exit", "type", "pwd"};
    private final String path = System.getenv("PATH");
    private final String[] paths = path.split(":");

    public String readType(String type) {

        for (String command: types) {
            if (command.equals(type)) {
                return type + " is a shell builtin";
            }
        }

        for (String path: paths) {
            File  file = new File(path, type);
            if (file.exists() && file.canExecute()) {
                return type + " is " + file.getAbsolutePath();
            }
        }
        return type + ": not found";
    }

    public String readProcess (String command) {
        for (String path: paths) {
            Path p = Path.of(path, command);
            if (Files.isExecutable(p))
                return p.toString();
        }
        return null;
    }
}
