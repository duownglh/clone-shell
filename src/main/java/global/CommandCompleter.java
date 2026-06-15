package global;

import org.jline.reader.Candidate;
import org.jline.reader.Completer;
import org.jline.reader.LineReader;
import org.jline.reader.ParsedLine;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommandCompleter {
    public static class ExecutableCompleter implements Completer {

        private final CommandRegistry commandRegistry;
        private Set<String> executables;
        private long cacheTime = 0;
        private static final long CACHE_DURATION = 60000;

        public ExecutableCompleter(CommandRegistry commandRegistry) {
            this.commandRegistry = commandRegistry;
            this.executables = new HashSet<>();
        }

        @Override
        public void complete(LineReader reader, ParsedLine line, List<Candidate> candidates) {
            String word = line.word();

            Set<String> commands = new HashSet<>();
            commands.addAll(commandRegistry.getBuiltinName());
            commands.addAll(getExecutables());

            commands.stream()
                    .filter(command -> command.startsWith(word))
                    .sorted()
                    .forEach(command -> {
                        candidates.add(new Candidate(command, command, null, null, " ", null, true));
                    });
        }

        private Set<String> getExecutables() {

            long currentTime = System.currentTimeMillis();
            // Return cached results if still valid
            if (currentTime - cacheTime < CACHE_DURATION && !executables.isEmpty()) {
                return executables;
            }

            // Rebuild cache
            executables = new HashSet<>();
            cacheTime = currentTime;

            String[] filesDir = PathDirection.PATH.split(File.pathSeparator);
            for (String dir : filesDir) {
                File file = new File(dir);
                if (!file.canRead() || !file.isDirectory()) {
                    continue;
                }
                File[] files = file.listFiles();
                if  (files == null) {
                    continue;
                }
                for (File f : files) {
                    if (f.isFile() && f.canExecute()) {
                        executables.add(f.getName());
                    }
                }
            }
            return executables;
        }

        public void refreshCache() {
            cacheTime = 0;
            executables.clear();
        }
    }
}
