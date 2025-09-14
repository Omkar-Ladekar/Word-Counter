import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class JavaFXExample extends Application {
    @Override
    public void start(Stage stage) {
        Button b = new Button("Click Me");
        Scene scene = new Scene(b, 300, 200);
        stage.setScene(scene);
        stage.setTitle("JavaFX Example");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
