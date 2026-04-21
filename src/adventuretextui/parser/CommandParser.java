package adventuretextui.parser;

public class CommandParser {

    public ParsedCommand parse(String line) {
        // Split input into verb + args.
        if (line == null) return new ParsedCommand("", new String[0]);

        String cleaned = line.trim();
        if (cleaned.isEmpty()) return new ParsedCommand("", new String[0]);

        String[] parts = cleaned.split("\\s+");
        String verb = parts[0].toLowerCase();
        String[] args = new String[Math.max(0, parts.length - 1)];
        for (int i = 1; i < parts.length; i++) args[i - 1] = parts[i];

        return new ParsedCommand(verb, args);
    }
}

