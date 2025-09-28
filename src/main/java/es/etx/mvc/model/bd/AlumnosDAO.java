package es.etx.mvc.model.bd;

import java.util.List;

import es.etx.mvc.model.Alumno;

public interface AlumnosDAO {
    
    public int insert(Alumno alumno) throws Exception;
    public Alumno get() throws Exception;
    public List<Alumno> getAll() throws Exception;


}
