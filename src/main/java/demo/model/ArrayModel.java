package demo.model;

import java.util.Random;

public class ArrayModel {
    private final Random rnd = new Random();
    private int[] values;

    public ArrayModel(int size) {
        reset(size);
    }

    public int size() {
        return values.length;
    }

    public int get(int index) {
        return values[index];
    }

    public int[] raw() {
        return values; // аккуратно: наружу отдаём ссылку (для простоты)
    }

    public void reset(int size) {
        values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = i + 1;
        }
        shuffle();
    }

    public void shuffle() {
        for (int i = values.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            swap(i, j);
        }
    }

    public void swap(int i, int j) {
        int t = values[i];
        values[i] = values[j];
        values[j] = t;
    }
}
