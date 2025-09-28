package es.etx.mvc.view;

import java.io.IOException;

import es.etx.mvc.controller.AlumnosController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class MenuViewController {
    
    @FXML
    private Button btnInsertar;

    @FXML
    private Button btnVer;

    @FXML
    private TextField insNombre;

    @FXML 
    private TextField insApellido;

    @FXML 
    private TextField insEdad;

    protected AlumnosController alumnosController;

    public void setAlumnosController(AlumnosController controller){

        this.alumnosController = controller;
    }

    @FXML
    void alertNoImplement(ActionEvent event){

        final String ALERT_TITLE = "No Implementado";
        final String ALERT_TEXT = "Esta acción no esta implementada por el momento";

        Alert alertNoImplement = new Alert(AlertType.INFORMATION);
        alertNoImplement.setTitle(ALERT_TITLE);
        alertNoImplement.setContentText(ALERT_TEXT);
        alertNoImplement.show();

    }

    @FXML
    void dataError(ActionEvent event){
        final String ERROR_TITLE = "Error en los datos";
        final String ERROR_TEXT = "Revisa bien la información insertada, revise que insertas un numero valido en edad";

        Alert alertNoImplement = new Alert(AlertType.ERROR);
        alertNoImplement.setTitle(ERROR_TITLE);
        alertNoImplement.setContentText(ERROR_TEXT);
        alertNoImplement.show();

    }

    @FXML
    void dataCorrect(ActionEvent event){
        final String ERROR_TITLE = "Se ha completado la inserción correctamente";
        final String ERROR_TEXT = "Los datos son correctos y se ha procedido correctamente";

        Alert alertNoImplement = new Alert(AlertType.ERROR);
        alertNoImplement.setTitle(ERROR_TITLE);
        alertNoImplement.setContentText(ERROR_TEXT);
        alertNoImplement.show();

    }

    @FXML
    void insertarAlumno(ActionEvent event) throws IOException{

        if (alumnosController.insertAlumno(insNombre.getText(), insApellido.getText(), insEdad.getText()) == -1) {
            
            dataError(event);
        } else {

            dataCorrect(event);
        }
    }

}
