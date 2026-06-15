package global;

import org.jline.reader.Candidate;
import org.jline.reader.Completer;
import org.jline.reader.LineReader;
import org.jline.reader.ParsedLine;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CommandCompleter {
    public static class ExecutableCompleter implements Completer {

        private final CommandRegistry commandRegistry;
        private Set<String> executables;
        private long cacheTime = 0;
        private static final long CACHE_DURATION = 60000;

        private String lastWord = "";
        private List<String> lastMatches = new ArrayList<>();
        private int tabCount = 0;

        public ExecutableCompleter(CommandRegistry commandRegistry) {
            this.commandRegistry = commandRegistry;
            this.executables = new HashSet<>();
        }

        @Override
        public void complete(LineReader reader, ParsedLine line, List<Candidate> candidates) {
            String word = line.word();
            if (!word.equals(lastWord)) {
                lastWord = word;
                tabCount = 0;
                lastMatches.clear();
            }

            tabCount++;

            Set<String> commands = new HashSet<>();
            commands.addAll(commandRegistry.getBuiltinName());
            commands.addAll(getExecutables());

            List<String> matches = commands.stream()
                    .filter(cmd -> cmd.startsWith(word))
                    .sorted()
                    .collect(Collectors.toList());

            lastMatches = matches;

            if (tabCount == 1) {
                if (matches.size() > 1) {
                    try {
                        reader.getTerminal().writer().write("\u0007");
                        reader.getTerminal().writer().flush();
                    } catch (Exception e) {
                        System.out.println("Error func complete: " + e.getMessage());
                    }
                }
                return;
            }

            if (tabCount == 2 && matches.size() > 1) {
                try {
                    reader.getTerminal().writer().println();
                    String matchList = matches.stream()
                            .collect(Collectors.joining("   "));
                    reader.getTerminal().writer().println(matchList);
                    reader.getTerminal().writer().println("$ ");
                    reader.getTerminal().writer().println(word);
                    reader.getTerminal().writer().flush();
                } catch (Exception e) {
                    System.out.println("Error func complete: " + e.getMessage());
                }
                return;
            }

            if (tabCount >= 3) {
                matches.forEach(match -> {
                    candidates.add(new Candidate(match, match, null, null, " ", null, true));
                });
            }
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
                if (files == null) {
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
