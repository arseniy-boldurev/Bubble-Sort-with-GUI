package demo.view;

import demo.model.ArrayModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BarsCanvasView {
    private final Canvas canvas;
    private final GraphicsContext g;

    private static final Color BG = Color.web("#1e1e1e");
    private static final Color BAR = Color.web("#4fc3f7");
    private static final Color HIGHLIGHT = Color.web("#ff9800");

    public BarsCanvasView(double width, double height) {
        this.canvas = new Canvas(width, height);
        this.g = canvas.getGraphicsContext2D();
    }

    public Canvas getNode() {
        return canvas;
    }

    public void render(ArrayModel model) {
        render(model, -1, -1);
    }

    public void render(ArrayModel model, int highlightA, int highlightB) {
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        // фон
        g.setFill(BG);
        g.fillRect(0, 0, w, h);

        int n = model.size();
        if (n == 0) return;

        double barW = w / n;

        for (int i = 0; i < n; i++) {
            double value = model.get(i);
            double barH = (value / n) * (h - 20);

            double x = i * barW;
            double y = h - barH;

            boolean hi = (i == highlightA || i == highlightB);
            g.setFill(hi ? HIGHLIGHT : BAR);

            g.fillRect(x, y, Math.max(1, barW - 1), barH);
        }
    }
}
