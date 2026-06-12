package global;

public class VariablePath {
    private String path;
    private static VariablePath instance;

    public static VariablePath getInstance() {
        if (instance == null) {
            instance = new VariablePath();
        }
        return instance;
    }

    public VariablePath() {
    }

    public String getPath() {
        if (path == null) {
            return System.getProperty("user.dir");
        }
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
