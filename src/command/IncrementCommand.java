package command;


import console.ConsoleOutput;
import counter.Counter;

public class IncrementCommand extends AbstractCommand {

    public IncrementCommand(ConsoleOutput output) {
        super("/inc", "Увеличить счетчик на 1", output);
    }

    @Override
    public void executeCommand(Counter counter) {
        counter.increment();
        output.printMessage("Счетчик увеличен на 1");
    }
}
