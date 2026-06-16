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
        //        private int tabCount = 0;
        private String lastCompletedPrefix = "";

        public ExecutableCompleter(CommandRegistry commandRegistry) {
            this.commandRegistry = commandRegistry;
            this.executables = new HashSet<>();
        }

        @Override
        public void complete(LineReader reader, ParsedLine line, List<Candidate> candidates) {
            String word = line.word();
            if (!word.equals(lastWord)) {
                lastWord = word;
//                tabCount = 0;
                lastMatches.clear();
                lastCompletedPrefix = word;
            }

//            tabCount++;

            Set<String> commands = new HashSet<>();
            commands.addAll(commandRegistry.getBuiltinName());
            commands.addAll(getExecutables());

            List<String> matches = commands.stream()
                    .filter(cmd -> cmd.startsWith(word))
                    .sorted()
                    .collect(Collectors.toList());

            lastMatches = matches;

            if (matches.isEmpty()) {
                return;
            }

            if (matches.size() == 1) {
                candidates.add(new Candidate(matches.get(0), matches.get(0), null, null, null, null, true));
                return;
            }

            String longestCommonPrefix = findLongestCommonPrefix(matches);
            if (longestCommonPrefix.equals(lastCompletedPrefix)) {
                try {
                    reader.getTerminal().writer().println();
                    String matchList = matches.stream().collect(Collectors.joining("   "));
                    reader.getTerminal().writer().println(matchList);
                    reader.getTerminal().writer().print("$ ");
                    reader.getTerminal().writer().print(lastCompletedPrefix);
                    reader.getTerminal().writer().flush();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                return;
            }

            lastCompletedPrefix = longestCommonPrefix;
            candidates.add(new Candidate(longestCommonPrefix, longestCommonPrefix, null, null, null, null, false));

//            if (tabCount == 1) {
//                if (matches.size() > 1) {
//                    reader.getTerminal().writer().write("\u0007");
//                    return;
//                } else if (matches.size() == 1) {
//                    candidates.add(new Candidate(matches.get(0), matches.get(0), null, null, " ", null, true));
//                    return;
//                }
//                return;
//            }

//            if (tabCount == 2 && matches.size() > 1) {
//                try {
//                    reader.getTerminal().writer().println();
//                    String matchList = matches.stream()
//                            .collect(Collectors.joining("   "));
//                    reader.getTerminal().writer().println(matchList);
//                    reader.getTerminal().writer().print("$ ");
//                    reader.getTerminal().writer().print(word);
//                    reader.getTerminal().writer().flush();
//                } catch (Exception e) {
//                    System.out.println("Error func complete: " + e.getMessage());
//                }
//                return;
//            }
//
//            if (tabCount >= 3) {
//                matches.forEach(match -> {
//                    candidates.add(new Candidate(match, match, null, null, " ", null, true));
//                });
//            }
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

        private String findLongestCommonPrefix(List<String> matches) {
            if (matches.isEmpty()) {
                return "";
            }
            if (matches.size() == 1) {
                return matches.get(0);
            }
            String reference = matches.get(0);
            int prefixLength = reference.length();
            for (int i = 1; i < matches.size(); i++) {
                String current = matches.get(i);
                int j = 0;
                while (j < prefixLength && j < current.length() && reference.charAt(j) == current.charAt(j)) {
                    j++;
                }
                prefixLength = Math.min(prefixLength, j);
                if (prefixLength == 0) {
                    break;
                }
            }
            return reference.substring(0, prefixLength);
        }
    }
}
