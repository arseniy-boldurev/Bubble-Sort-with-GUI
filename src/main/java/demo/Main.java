package demo;

import demo.model.ArrayModel;
import demo.sort.BubbleSortStepper;
import demo.sort.SortStep;
import demo.view.BarsCanvasView;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private static final int W = 900;
    private static final int H = 450;

    private ArrayModel model;
    private BarsCanvasView view;
    private BubbleSortStepper bubble;

    private boolean running = false;
    private int highlightA = -1;
    private int highlightB = -1;

    private long lastStepNanos = 0;

    // UI controls
    private Spinner<Integer> sizeSpinner;
    private Slider speedSlider;
    private Button shuffleBtn, stepBtn, startPauseBtn, resetBtn;

    @Override
    public void start(Stage stage) {
        // --- model/view/algorithm
        model = new ArrayModel(80);
        view = new BarsCanvasView(W, H);
        bubble = new BubbleSortStepper(model);

        // --- UI controls
        sizeSpinner = new Spinner<>(10, 300, 80);
        sizeSpinner.setEditable(true);

        speedSlider = new Slider(1, 200, 60); // шагов в секунду
        speedSlider.setShowTickMarks(true);
        speedSlider.setShowTickLabels(true);

        shuffleBtn = new Button("Перемешать");
        stepBtn = new Button("Шаг");
        startPauseBtn = new Button("Старт");
        resetBtn = new Button("Сброс");

        Label nLabel = new Label("Элементов:");
        Label speedLabel = new Label("Скорость (шаг/сек):");

        HBox controls = new HBox(10,
                nLabel, sizeSpinner,
                speedLabel, speedSlider,
                shuffleBtn, stepBtn, startPauseBtn, resetBtn
        );
        controls.setPadding(new Insets(10));

        // --- layout
        BorderPane root = new BorderPane();
        root.setTop(controls);
        root.setCenter(new StackPane(view.getNode()));
        BorderPane.setMargin(view.getNode(), new Insets(10));

        // --- theme (dark)
        root.setStyle("-fx-background-color: #1e1e1e;");
        controls.setStyle("-fx-background-color: #2b2b2b; -fx-background-radius: 8;");

        String labelStyle = "-fx-text-fill: #dddddd;";
        nLabel.setStyle(labelStyle);
        speedLabel.setStyle(labelStyle);

        String btnStyle = "-fx-background-color: #3c3f41; -fx-text-fill: #ffffff;";
        shuffleBtn.setStyle(btnStyle);
        stepBtn.setStyle(btnStyle);
        startPauseBtn.setStyle(btnStyle);
        resetBtn.setStyle(btnStyle);

        // Немного стилизуем спиннер и слайдер (минимально)
        sizeSpinner.setStyle("-fx-background-color: #3c3f41; -fx-text-fill: #ffffff;");
        speedSlider.setStyle("-fx-control-inner-background: #3c3f41;");

        Scene scene = new Scene(root);

        // --- handlers
        shuffleBtn.setOnAction(e -> {
            stopRun();
            model.shuffle();
            bubble.reset();
            clearHighlights();
            render();
        });

        resetBtn.setOnAction(e -> {
            stopRun();
            model.reset(sizeSpinner.getValue());
            bubble.reset();
            clearHighlights();
            render();
        });

        stepBtn.setOnAction(e -> {
            stopRun();
            doOneStep();
            render();
        });

        startPauseBtn.setOnAction(e -> {
            if (bubble.isDone()) return;
            running = !running;
            startPauseBtn.setText(running ? "Пауза" : "Старт");
        });

        sizeSpinner.valueProperty().addListener((obs, oldV, newV) -> {
            if (running) return;
            model.reset(newV);
            bubble.reset();
            clearHighlights();
            render();
        });

        // --- animation loop
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!running) {
                    render();
                    return;
                }

                double stepsPerSecond = speedSlider.getValue();
                long interval = (long) (1_000_000_000L / stepsPerSecond);

                if (now - lastStepNanos >= interval) {
                    doOneStep();
                    lastStepNanos = now;
                }

                render();
            }
        };
        timer.start();

        // first render
        render();

        stage.setTitle("Визуализация пузырьковой сортировки");
        stage.setScene(scene);
        stage.show();

        view.getNode().requestFocus();
    }

    private void doOneStep() {
        if (bubble.isDone()) {
            stopRun();
            clearHighlights();
            return;
        }

        SortStep step = bubble.step();
        if (step.done) {
            stopRun();
            clearHighlights();
        } else {
            highlightA = step.a;
            highlightB = step.b;
        }
    }

    private void render() {
        view.render(model, highlightA, highlightB);
    }

    private void stopRun() {
        running = false;
        startPauseBtn.setText("Старт");
    }

    private void clearHighlights() {
        highlightA = -1;
        highlightB = -1;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
