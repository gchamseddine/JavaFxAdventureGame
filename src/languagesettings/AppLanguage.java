package languagesettings;

public enum AppLanguage {
    EN("en", "English"),
    FR("fr", "Français");

    private final String code;
    private final String label;

    AppLanguage(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String code() {
        return code;
    }

    public String label() {
        return label;
    }

    public static AppLanguage fromCode(String code) {
        if (code == null) return EN;
        String c = code.trim().toLowerCase();
        return switch (c) {
            case "fr", "fra", "french" -> FR;
            case "en", "eng", "english" -> EN;
            default -> EN;
        };
    }
}

