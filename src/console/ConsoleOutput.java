package console;

import logger.Logger;

public class ConsoleOutput {

    private final Logger logger;

    public ConsoleOutput() {
        this.logger = new Logger();
    }

    public ConsoleOutput(Logger logger) {
        this.logger = logger;
    }

    public void printMessage(String message){
        logger.info(message);
    }

    public void printStartInfo(long counterValue) {
        logger.info("Приложение запущено");
    }

    public void printShutdownInfo(long counterValue) {
        logger.info("Завершаю работу.");
    }

    public void printCounterState(long value) {
        logger.info("Счетчик: " + value);
    }

    public void printCommandAccepted(String command) {
        logger.info("Выполняется команда: " + command);
    }

    public void printCounterLoaded(long value) {
        logger.info("Счетчик загружен, значение " + value);
    }

    public void printCounterSaved(long value) {
        logger.info("Счетчик сохранен, значение " + value);
    }

    public void printUnknownCommand(String command) {
        logger.warn("Неизвестная команда: " + command);
    }


    public void printSaveError(String details) {
        logger.error("Не удалось сохранить счетчик: " + details);
    }

    public void printLoadError(String details) {
        logger.error("Ошибка загрузки счетчика: " + details);
    }

    public void printPrompt() {
        System.out.print("-> ");
    }
}
