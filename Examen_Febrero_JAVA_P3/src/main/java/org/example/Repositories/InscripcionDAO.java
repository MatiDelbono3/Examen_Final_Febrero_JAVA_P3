package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

import org.example.Connections.HibernateUtils;
import org.example.DTO.DtoReporteInscripciones;
import org.example.Entities.Inscripcion;
import org.example.Entities.Alumno;
import org.hibernate.Session;




public class InscripcionDAO {
    public void CrearInscripcion(Inscripcion inscripcion) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(inscripcion);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public DtoReporteInscripciones generarReporteInscripciones() {
        CompletableFuture<List<DtoReporteInscripciones.EstadisticaAlumno>> inscripcionesPorAlumnoFuture = CompletableFuture.supplyAsync(() -> {
            try (Session session = HibernateUtils.getSession()) {
                return session.createQuery(
                                "SELECT new org.example.DTO.DtoReporteInscripciones.EstadisticaAlumno(i.idAlumno, COUNT(i)) " +
                                        "FROM Inscripciones i GROUP BY i.idAlumno", DtoReporteInscripciones.EstadisticaAlumno.class)
                        .list();
            }
        });

        CompletableFuture<List<DtoReporteInscripciones.EstadisticaEstado>> inscripcionesPorEstadoFuture = CompletableFuture.supplyAsync(() -> {
            try (Session session = HibernateUtils.getSession()) {
                return session.createQuery(
                                "SELECT new org.example.DTO.DtoReporteInscripciones.EstadisticaEstado(i.estado, COUNT(i)) " +
                                        "FROM Inscripciones i GROUP BY i.estado", DtoReporteInscripciones.EstadisticaEstado.class)
                        .list();
            }
        });

        CompletableFuture.allOf(inscripcionesPorAlumnoFuture, inscripcionesPorEstadoFuture).join();

        try {
            List<DtoReporteInscripciones.EstadisticaAlumno> inscripcionesPorAlumno = inscripcionesPorAlumnoFuture.get();
            List<DtoReporteInscripciones.EstadisticaEstado> inscripcionesPorEstado = inscripcionesPorEstadoFuture.get();
            return new DtoReporteInscripciones(inscripcionesPorAlumno, inscripcionesPorEstado);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
