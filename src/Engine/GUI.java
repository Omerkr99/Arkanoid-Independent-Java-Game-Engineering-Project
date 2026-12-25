package Engine;

import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.stage.Stage;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

/**
 * חלון המשחק, מבוסס JavaFX.
 * לולאת המשחק רצה ב-thread שיצר את ה-GUI; הציור עצמו מתבצע ב-thread של JavaFX.
 */
public class GUI {

    private final int width;
    private final int height;
    private final Canvas canvas;
    private final FxKeyboardSensor keyboard = new FxKeyboardSensor();

    /** הפריים האחרון שטרם צויר. אם הציור מפגר, פריימים ישנים מוחלפים. */
    private final AtomicReference<CanvasDrawSurface> pendingFrame = new AtomicReference<>();

    public GUI(String title, int width, int height) {
        this.width = width;
        this.height = height;
        this.canvas = new Canvas(width, height);

        CompletableFuture<Void> ready = new CompletableFuture<>();
        Platform.startup(() -> {
            try {
                openWindow(title);
                ready.complete(null);
            } catch (Throwable t) {
                ready.completeExceptionally(t);
            }
        });
        ready.join();
    }

    private void openWindow(String title) {
        Scene scene = new Scene(new Group(canvas), width, height);
        keyboard.attachTo(scene);

        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setOnCloseRequest(e -> close());
        stage.focusedProperty().addListener((obs, was, focused) -> {
            if (!focused) keyboard.releaseAll();
        });
        stage.show();
    }

    public DrawSurface getDrawSurface() {
        return new CanvasDrawSurface(width, height);
    }

    public void show(DrawSurface surface) {
        CanvasDrawSurface frame = (CanvasDrawSurface) surface;
        frame.markShown();
        if (pendingFrame.getAndSet(frame) == null) {
            Platform.runLater(() -> pendingFrame.getAndSet(null).renderTo(canvas.getGraphicsContext2D()));
        }
    }

    public KeyboardSensor getKeyboardSensor() {
        return keyboard;
    }

    /** סוגר את החלון ומסיים את התוכנית. */
    public void close() {
        System.exit(0);
    }
}
