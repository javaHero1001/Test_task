package counter;

import console.ConsoleOutput;

import java.io.*;

public class CounterStorage {
    public static final String FILE_NAME = "counter.ser";

    private ConsoleOutput output;

    public CounterStorage(ConsoleOutput output) {
        this.output = output;
    }

    public Counter load() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new Counter();
        }

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))) {
            Counter loadCounter = (Counter) objectInputStream.readObject();
            output.printCounterLoaded(loadCounter.getValue());
            return loadCounter;
        } catch (IOException | ClassNotFoundException e) {
            output.printLoadError(e.getMessage());
            return new Counter();
        }
    }

    public boolean save(Counter counter) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            objectOutputStream.writeObject(counter);
            output.printCounterSaved(counter.getValue());
            return true;
        } catch (IOException e) {
            output.printSaveError(e.getMessage());
            return false;
        }
    }
}