package command;

import interf.Command;
import interf.Description;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EchoCommand implements Command, Description {

    @Override
    public int execute(String[] args) {
        String result = Arrays.stream(args)
                .skip(1)
                .collect(Collectors.joining(" "));
        System.out.println(result);

        return 0;
    }

    @Override
    public String getDescription() {
        return ": command not found";
    }
}
