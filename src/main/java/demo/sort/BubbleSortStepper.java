package demo.sort;

import demo.model.ArrayModel;

public class BubbleSortStepper {
    private final ArrayModel model;

    private int i = 0;
    private int j = 0;
    private boolean done = false;

    public BubbleSortStepper(ArrayModel model) {
        this.model = model;
    }

    public boolean isDone() {
        return done;
    }

    public void reset() {
        i = 0;
        j = 0;
        done = false;
    }

    public SortStep step() {
        if (done) return SortStep.done();

        int n = model.size();
        if (n <= 1) {
            done = true;
            return SortStep.done();
        }

        // если внешний цикл завершён
        if (i >= n - 1) {
            done = true;
            return SortStep.done();
        }

        // если дошли до конца внутреннего цикла - переключаемся на следующий i
        if (j >= n - 1 - i) {
            j = 0;
            i++;
            return step(); // сразу сделать следующий осмысленный шаг сравнения
        }

        int left = j;
        int right = j + 1;

        boolean swapped = false;
        if (model.get(left) > model.get(right)) {
            model.swap(left, right);
            swapped = true;
        }

        j++;
        return SortStep.compare(left, right, swapped);
    }
}
