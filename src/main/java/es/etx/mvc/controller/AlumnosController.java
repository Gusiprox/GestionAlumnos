package es.etx.mvc.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import es.etx.mvc.Main;
import es.etx.mvc.model.Alumno;
import es.etx.mvc.model.bd.AlumnosDAOImp;
import es.etx.mvc.view.MenuViewController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AlumnosController extends Application{

    private final static String VIEW_MAIN = "view/menuView.fxml";
    private Scene scene;
    AlumnosDAOImp dao = new AlumnosDAOImp();

    @Override
    public void start(Stage stage) throws IOException {

        stage.setScene(cargarVista(VIEW_MAIN));
        stage.show();
    }
    
    private Scene cargarVista(String ficheroView) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(ficheroView));
        Parent root = (Parent)fxmlLoader.load();

        MenuViewController viewController = fxmlLoader.<MenuViewController>getController();
        viewController.setAlumnosController(this);
        Scene scene = new Scene(root); 
        
        return scene;
    }

    public int insertAlumno(String nombre, String apellido, String edad) throws IOException{

        try {
            int edadInt = Integer.parseInt(edad);
            Alumno alumno = new Alumno(nombre, apellido, edadInt);

            return dao.insert(alumno);

        } catch (Exception e) {
            return -1;
        }
    }

    public List<List<String>> getAllAlumnos() throws IOException{
        try {
            List<List<String>> alumnosArrayString = new ArrayList<>();
            List<Alumno> alumnos = dao.getAll();

            for (Alumno alumno : alumnos) {

                List<String> alumnoList = new ArrayList<>();

                alumnoList.add(alumno.getNombre());
                alumnoList.add(alumno.getApellidos());
                alumnoList.add(String.valueOf(alumno.getEdad()));

                alumnosArrayString.add(alumnoList);
                
            }

            return alumnosArrayString;

        } catch (Exception e) {
            throw new IOException();
        }
    }   

}