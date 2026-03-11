package logger;

public class Logger {
    private LogLevel logLevel;

    public Logger() {
        this(LogLevel.INFO);
    }

    public Logger(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    public void info(String message) {
        System.out.println(String.format("[%-5s] %s", LogLevel.INFO, message));
    }

    public void warn(String message) {
        System.out.println(String.format("[%-5s] %s", LogLevel.WARN, message));
    }

    public void error(String message) {
        System.out.println(String.format("[%-5s] %s", LogLevel.ERROR, message));
    }
}