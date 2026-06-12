package global;

public class PathDirection {
    public static String PATH = System.getenv("PATH");
    public static String[] PATHS = PATH.split(":");
}
