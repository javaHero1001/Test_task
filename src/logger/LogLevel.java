package logger;

public enum LogLevel {
    INFO("INFO"),
    WARN("WARN"),
    ERROR("ERROR");

    private String name;

    LogLevel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}