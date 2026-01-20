package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.Entities.Inscripcion;
import org.example.Entities.Alumno;
import org.hibernate.Session;




public class AlumnoDAO {
    public void CrearAlumno(Alumno alumno) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(alumno);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public List<Alumno> ObtenerAlumnos(Integer  id) {
    try (Session session = HibernateUtils.getSession()) {

        CriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<Alumno> query = builder.createQuery(Alumno.class);
        Root<Alumno> root = query.from(Alumno.class);

        List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

        // Id criteria
        if (id != 0) {
            predicates.add(builder.equal(root.get("IdAlumno"),id));
        }
        // Add where clause only if there are predicates
        if (!predicates.isEmpty()) {
            query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        }

        // Usar TypedQuery en lugar de Query
        return session.createQuery(query).getResultList();
    } catch (Exception e) {
        e.printStackTrace();
        return Collections.emptyList();
    }
}
}