package command;

import console.ConsoleOutput;
import counter.Counter;

public class StopCommand extends AbstractCommand {

    private Runnable stopAction;

    public StopCommand(ConsoleOutput output, Runnable stopAction) {
        super("/stop", "Завершить работу приложения", output);
        this.stopAction = stopAction;
    }

    @Override
    public void execute(Counter counter) {
        output.printShutdownInfo(counter.getValue());
        stopAction.run();
    }

    @Override
    public void executeCommand (Counter counter) {};
}
