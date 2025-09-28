package es.etx.mvc;

import es.etx.mvc.controller.AlumnosController;
import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        
        AlumnosController alumnosController = new AlumnosController();

        Application.launch(AlumnosController.class, args);
    }
}