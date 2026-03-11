package counter;

import java.io.Serializable;

public class Counter implements Serializable {
    private static final long serialVersionUID = 1L;
    private long value;

    public Counter() {
        this.value = 0L;
    }

    public Counter(long initialValue) {
        this.value = initialValue;
    }

    public long getValue() {
        return value;
    }

    public void increment() {
        value++;
    }

    public void reset() {
        value = 0L;
    }

}