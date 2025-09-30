# Documentación Gestión Alumnos 

### Objetivo de la aplicación
El objetivo es hacer test sobre las funcionalidades añadidas, como insertar alumnos y obtener un listado de ellos.
Estas tampoco tienen que funcionar dado que se usara un Mock para probarlas, se requiere saber si `AlumnosController` funciona correctamente

---

### Funcionalidad del codigo:

>Esta aplicación esta hecha con maven, JavaFX, Mockito y Junit. Siguiendo la estructura de MVC

La aplicación visual (JavaFX) esta a medio completar, los botones de la pantalla deberian sacar pestañas en las que gestionar a los alumnos, pero estan contempladas para aparecer en `ManuViewController` asi que solo faltaría implementar las pesatañas y hacer que llamen a las funciones ya creadas.

Esta aplicación usa la estructura de MVC por lo que la vista y el modelo no interactuan
#### MenuViewController
Esta parte maneja el fichero `menuView.fxml` mandando informacion al controlador

**Esta función llama al controlador para que inserte los alumnos con la informacion que hay en los bloques de texto**
```java
    @FXML
    void insertarAlumno(ActionEvent event) throws IOException{

        if (alumnosController.insertAlumno(insNombre.getText(), insApellido.getText(), insEdad.getText()) == -1) {
            
            dataError(event);
        } else {

            dataCorrect(event);
        }

    }
```

#### AlumnosController

Ejecuta todas las acciones de control
**Esta función manda a insertar el alumno para que lo maneje el dao** 
```java
    public int insertAlumno(String nombre, String apellido, String edad) throws IOException{

        try {
            int edadInt = Integer.parseInt(edad);
            Alumno alumno = new Alumno(nombre, apellido, edadInt);

            return dao.insert(alumno);

        } catch (Exception e) {
            return -1;
        }
    }
```
#### AlumnosControllerTest

Esta clase usa Junit para hacer los test, y Mockito para emular la funcionalidad de la DB, que en este caso sería `AlumnosDAOImp` 

Esta clase tiene 2 test:

Este test comprueba si manda los datos correctamete, y el mock retorna 1 si se inserta una clase Alumno correctamente, en caso que falle regresa -1 que es la ultima prueba en la que mando una letra donde edad
```java
public void insertAlumnoTest() throws Exception{

        Mockito.when(dao.insert(any())).thenReturn(1);

        assertAll( "Inserccion",
            () -> assertEquals(1, controller.insertAlumno("Maria", "Algo", "18")),
            () -> assertEquals(1, controller.insertAlumno("Pablo", "Numero1", "20")),
            () -> assertEquals(1, controller.insertAlumno("Numero2", "Numero", "9")),
            () -> assertEquals(1, controller.insertAlumno("Manuel", "Garcia", "0")),
            () -> assertEquals(1, controller.insertAlumno("Manuel", "Garcia", "-1"))
        );

        assertEquals(-1, controller.insertAlumno("Maria", "Algo", "letra"), "Si la edad no es un entero regresa -1");
    }
```

Esta parte devuelve una lista de una lista de arrays, ya que MenuViewController no deberia manejar model, tampoco debería manejar Alumnos, por lo que la otra forma de mandarle los datos es asi, de forma que cuando lo maneje MenuViewController haga algo como `lista.get(0).get(0)` para obtener el nombre etc.
```java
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
```

**Y esta parte la probamos con el test**
Funcionalidad: Crea una lista de alumnos para que el mockito lo regrese, ahora con esto creamos una lista de listas String, que es lo que devuelve el AlumnosController para tener los datos sin usar la clase Alumno.
Con esto creado podemos probar ejemplos de como la clase `MenuViewController` maneja la lista de alumnos
```java
    @Test
    public void getAllAlumnosTest() throws Exception{

        final int NOMBRE_NUM = 0;
        final int APELLIDO_NUM = 1;
        final int EDAD_NUM = 2;

        List<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("Nombre1", "Apellido1", 20));
        alumnos.add(new Alumno("Nombre2", "Apellido2", 21));
        alumnos.add(new Alumno("Nombre3", "Apellido3", 22));

        Mockito.when(dao.getAll()).thenReturn(alumnos);

        List<List<String>> listaAlumnos = controller.getAllAlumnos();

        assertAll(
          () -> assertEquals("Nombre1", listaAlumnos.get(0).get(NOMBRE_NUM), "0: Alumno1 - Nombre"),
          () -> assertEquals("Apellido2", listaAlumnos.get(1).get(APELLIDO_NUM), "1: Alumno2 - Apellido"),
          () -> assertEquals("22", listaAlumnos.get(2).get(EDAD_NUM), "1: Alumno3 - edad"),
          () -> assertEquals("Nombre3", listaAlumnos.get(2).get(NOMBRE_NUM), "1: Alumno3 - nombre")

        );
    }
```
>Cuando me puse a hacer pruebas no se me ocurrio otra manera de forzarlo mas que mandarle un ArrayIndexOutOfBoundsException pero como en principio eso no debería ocurrir lo deje así

---

### Anotaciones:
- Intenté agregar lombok pero algo pasaba y no me dejó
- El uso de la interfaz esta incompleto
- La estructura de uso de db esta hecha en base a la de ende-junit-calculadora 
- La funcion de `get()` de la parte de `model/bd/AlumnosDAOImp.java` devuelve ya un Alumno asumiendo que esto lo puede hacer la misma clase obteniendo los datos de la BD y transformandolos, en caso de que no funcionase asi y regresase un String habria que cambialo y que el `controler/AlumnosController.java` lo transforme
- Para mas sencillez Alumnos se construye con edad en vez de con fecha de nacimiento
- Revisar si esta parte esta bien:
```java
    public int insertAlumno(String nombre, String apellido, String edad ) throws IOException{

        try {
            int edadInt = Integer.parseInt(edad);
            Alumno alumno = new Alumno(nombre, apellido, edadInt);
            AlumnosDAOImp dao = new AlumnosDAOImp();

            return dao.insert(alumno);

        } catch (Exception e) {
            return -1;
        }
    }
```
>Motivo: Crear un AlumnosDAOImp nuevo cada vez que inserto un nuevo alumno se siente que esta mal hecho, por eso lo he pasado para que, cuando se cree el AlumnosController se cree el dao una sola vez, pero me sigue pareciendo que falta algo.

- Esta parte no se manejar excepciones correctamente pero dudo que este bien hecho lanzando directamente el IOException sin nadie que la pueda manejar

```Java
    @FXML
    void insertarAlumno(ActionEvent event) throws IOException{

        alumnosController.insertAlumno(insNombre.getText(), insApellido.getText(), insEdad.getText());
    }
```

- Aqui se tendría que crear una función de alerta general para solo pasarle el TITLE y el TEXT, y asi no repetir codigo, pero no se hasta que punto puede fallar hacer una funcion de FXML con parametros propios, o como evitar que SceneBuilder no pueda ejecutarlo y asi evitar errores etc
```Java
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
```

- Esto acepta que la edad sea un valor negativo, como eso se arreglaría mandando una fecha de nacimiento, la cual tendria que ser validada etc, no voy a hacer que pete con valores raros

```java
    () -> assertEquals(1, controller.insertAlumno("Manuel", "Garcia", "-1"))
```

- Cuando se implemente al completo el MenuViewController se usara el getAll() para obtener la lista de los Alumnos

---

## Notas de cambios

En el modelo había un get() vacio que se me paso borrarlo