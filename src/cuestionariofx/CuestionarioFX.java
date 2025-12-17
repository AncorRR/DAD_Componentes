package cuestionariofx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * UT02-01 Aplicación con componentes integrados
 * @author Ancor Rubio Rodriguez
 */

public class CuestionarioFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Cargamos el FXML
        Parent root = FXMLLoader.load(getClass().getResource("Cuestionario.fxml"));
        
        // Creamos la escena
        Scene scene = new Scene(root);
        
        // Asignamos el titulo y mostramos
        stage.setTitle("Cuestionario de Gustos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}