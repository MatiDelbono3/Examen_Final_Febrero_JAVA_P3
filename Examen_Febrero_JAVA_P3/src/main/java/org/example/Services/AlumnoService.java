package org.example.Services;

import java.util.List;

import org.example.Entities.Alumno;
import org.example.Repositories.AlumnoDAO;

public class AlumnoService {

    private AlumnoDAO alumnoDAO;

    public  AlumnoService( AlumnoDAO alumnoDAO)
    {
        this.alumnoDAO = alumnoDAO;
    }

    public void CrearAlumno(Alumno alumno) {

        if (alumno.getNombre() == null || alumno.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (alumno.getDNI()==0) {
            throw new IllegalArgumentException("El DNI no es valido");
        }

        alumnoDAO.CrearAlumno(alumno);
    }
}