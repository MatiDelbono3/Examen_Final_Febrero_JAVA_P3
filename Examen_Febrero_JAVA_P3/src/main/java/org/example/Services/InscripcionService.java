package org.example.Services;

import java.time.LocalDate;
import java.util.List;

import org.example.Entities.Alumno;
import org.example.Entities.Inscripcion;
import org.example.Repositories.InscripcionDAO;


public class InscripcionService {

    private InscripcionDAO inscripcionDAO;

    public InscripcionService(InscripcionDAO inscripcionDAO) {
    }

    public void CrearInscripcion(Inscripcion inscripcion) {

        if (inscripcion.getAlumno() == null) {
            throw new IllegalArgumentException("El alumno es obligatorio");
        }
        if (inscripcion.getMateria().isEmpty()) {
            throw new IllegalArgumentException("La materia es obligatoria");
        }
        if (inscripcion.getNotaFinal() >= 1 && inscripcion.getNotaFinal() <=10) {
            throw new IllegalArgumentException("La materia es obligatoria");
        }

        inscripcionDAO.CrearInscripcion(inscripcion);
    }

}
