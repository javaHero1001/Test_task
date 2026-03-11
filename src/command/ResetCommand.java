package command;

import console.ConsoleOutput;
import counter.Counter;

public class ResetCommand extends AbstractCommand {

    public ResetCommand(ConsoleOutput output) {
        super("/reset", "Сбросить счетчик в 0", output);
    }

    @Override
    public void executeCommand(Counter counter){
        counter.reset();
        output.printMessage("Счетчик сброшен");
    }
}
