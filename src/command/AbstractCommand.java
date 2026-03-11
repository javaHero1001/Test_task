package command;

import console.ConsoleOutput;
import counter.Counter;

public abstract class AbstractCommand {
    protected final ConsoleOutput output;
    private final String command;
    private final String description;

    public AbstractCommand(String command, String description, ConsoleOutput output) {
        this.command = command;
        this.description = description;
        this.output = output;
    }

    public String getCommand () {
        return command;
    }

    public String getDescription () {
        return description;
    }

    public void execute (Counter counter){
        output.printCommandAccepted(command);
        executeCommand(counter);
        output.printCounterState(counter.getValue());
    }

    public abstract void executeCommand (Counter counter);
}