package interf;

@FunctionalInterface
public interface Command {
    int execute (String[] args);
}
