public enum Priority {
    HIGH,
    MEDIUM,
    LOW;

    public static Priority fromString(String s) {
        if (s == null) return LOW;
        switch (s.trim().toUpperCase()) {
            case "HIGH": return HIGH;
            case "MEDIUM": return MEDIUM;
            case "LOW": return LOW;
            default: return LOW;
        }
    }
}
