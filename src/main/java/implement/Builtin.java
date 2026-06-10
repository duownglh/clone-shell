package implement;

import java.io.File;

public class Builtin {
    private final String[] types = {"echo", "exit", "type"};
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
}
