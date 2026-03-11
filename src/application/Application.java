package application;

import command.AbstractCommand;
import command.IncrementCommand;
import command.ResetCommand;
import command.StopCommand;
import console.ConsoleOutput;
import counter.Counter;
import counter.CounterStorage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Application {
    private ConsoleOutput output;
    private Counter counter;
    private CounterStorage storage;
    private Map<String, AbstractCommand> commands;
    private boolean running;

    public Application() {
        this.output = new ConsoleOutput();
        this.storage = new CounterStorage(output);
        this.counter = storage.load();
        this.commands = new LinkedHashMap<>();
        this.running = true;

        registerCommands();
    }

    private void registerCommands() {
        AbstractCommand inc = new IncrementCommand(output);
        AbstractCommand reset = new ResetCommand(output);
        AbstractCommand stop = new StopCommand(output, this::shutdown);

        commands.put(inc.getCommand(), inc);
        commands.put(reset.getCommand(), reset);
        commands.put(stop.getCommand(), stop);
    }

    private void shutdown() {
        storage.save(counter);
        running = false;
    }

    private void processInput(String input) {
        AbstractCommand command = commands.get(input);

        if (command != null) {
            command.execute(counter);
        } else {
            output.printUnknownCommand(input);
            printHelp();
        }
    }

    private void printHelp() {
        output.printMessage("");
        output.printMessage("Доступные команды:");
        for (AbstractCommand cmd : commands.values()) {
            output.printMessage(" " + cmd.getCommand() + " - " + cmd.getDescription());
        }
        output.printMessage("");
    }

    public void run() {
        output.printStartInfo(counter.getValue());
        printHelp();

        try (Scanner scanner = new Scanner(System.in)) {
            while (running) {
                output.printPrompt();

                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    continue;
                }

                processInput(input);
            }
        } catch (NoSuchElementException e) {
            output.printMessage("Ввод прерван. Сохраняю состояние.");
            shutdown();
        }
    }

    public static void main(String[] args) {
        Application app = new Application();
        app.run();
    }
}