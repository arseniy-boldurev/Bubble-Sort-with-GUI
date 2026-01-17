package demo.sort;

public class SortStep {
    public final int a;        // индекс 1 для подсветки
    public final int b;        // индекс 2 для подсветки
    public final boolean swapped;
    public final boolean done;

    private SortStep(int a, int b, boolean swapped, boolean done) {
        this.a = a;
        this.b = b;
        this.swapped = swapped;
        this.done = done;
    }

    public static SortStep compare(int a, int b, boolean swapped) {
        return new SortStep(a, b, swapped, false);
    }

    public static SortStep done() {
        return new SortStep(-1, -1, false, true);
    }
}
