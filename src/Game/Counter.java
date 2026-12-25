package Game;

public class Counter {
    private int value;
    public Counter(int initial) {
        this.value = initial;
    }
    public void increase(int number) {
        this.value += number;
    }
    public void decrease(int number) {
        this.value -= number;
    }
    public int getValue() {
        return this.value;
    }

    public void reset() {
        this.value = 0;
    }
}