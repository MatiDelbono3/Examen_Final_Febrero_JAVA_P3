package org.example;

import java.time.LocalDate;

import org.example.Entities.Alumno;

import org.example.Entities.Inscripcion;
import org.example.Repositories.AlumnoDAO;
import org.example.Repositories.InscripcionDAO;
import org.example.Services.AlumnoService;
import org.example.Services.InscripcionService;


public class Main {

    public static void main(String[] args) {


        AlumnoService alumnoService = new AlumnoService(new AlumnoDAO());
        InscripcionService inscripcionService=new InscripcionService(new InscripcionDAO());

        try {
            Alumno nuevoAlumno = new Alumno( "Juan Bautista Dutto", 45231687, true);
            alumnoService.CrearAlumno(nuevoAlumno);
            System.out.println("Alumno creado con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear alumno: " + e.getMessage());
        }
        try {
            Inscripcion nuevaInscripcion = new Inscripcion( new Alumno("Juan Bautista Dutto", 45231687, true),  LocalDate.of(2021, 02, 15), "Programación II", "Aprobada", 5);
            inscripcionService.CrearInscripcion(nuevaInscripcion);
            System.out.println("Inscripcion creada con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear inscripcion: " + e.getMessage());
        }

    }
}
