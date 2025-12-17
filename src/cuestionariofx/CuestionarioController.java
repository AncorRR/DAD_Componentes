package cuestionariofx;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.AnchorPane; 

public class CuestionarioController implements Initializable {

    // Contenedor principal
    @FXML private AnchorPane rootPane; 

    // RadioButtons
    @FXML private RadioButton radioGato;
    @FXML private RadioButton radioPerro;
    @FXML private RadioButton radioZorro;

    // CheckBoxes 
    @FXML private CheckBox checkAzul;
    @FXML private CheckBox checkVerde;
    @FXML private CheckBox checkAmarillo;
    @FXML private CheckBox checkBlanco;
    @FXML private CheckBox checkRojo;
    @FXML private CheckBox checkNegro;

    // Botones de accion
    @FXML private ToggleButton btnModo; 
    @FXML private Button btnEnviar;     

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Logica para que solo se seleccione una opcion
        ToggleGroup grupoAnimales = new ToggleGroup();
        radioGato.setToggleGroup(grupoAnimales);
        radioPerro.setToggleGroup(grupoAnimales);
        radioZorro.setToggleGroup(grupoAnimales);
    }    

    @FXML
    private void cambiarModo(ActionEvent event) {
        // Si el boton esta pulsado, activamos modo noche
        if (btnModo.isSelected()) {
            rootPane.getStyleClass().add("modo-noche");
            btnModo.setText("Modo Dia"); // Cambiamos el texto del boton
        } else {
            // Si no, quitamos el modo noche 
            rootPane.getStyleClass().remove("modo-noche");
            btnModo.setText("Modo Noche");
        }
    }

    @FXML
    private void enviarFormulario(ActionEvent event) {
        // Mostrar la alerta
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Formulario Enviado");
        alerta.setHeaderText(null);
        alerta.setContentText("¡Tus respuestas han sido enviadas!");
        
        // Esperar a que el usuario cierre la alerta
        alerta.showAndWait();

        // Cerrar el programa
        Platform.exit();
        System.exit(0);
    }
}