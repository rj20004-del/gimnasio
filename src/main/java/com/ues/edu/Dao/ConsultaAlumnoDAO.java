/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.edu.Dao;


import com.ues.edu.modelo.Alumno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;
/**
 *
 * @author MINEDUCYT
 */

public class ConsultaAlumnoDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("proyecto");

    public List<Alumno> obtenerCatalogoAlumnos() {
        EntityManager em = emf.createEntityManager();
        List<Alumno> resultado = null;
        try {
            // Se fuerza la carga de relaciones perezosas (LAZY) para evitar NullPointerException
            String jpql = "SELECT DISTINCT a FROM Alumno a "
                        + "LEFT JOIN FETCH a.usuario u "
                        + "LEFT JOIN FETCH u.rol r "
                        + "LEFT JOIN FETCH a.inscripciones i "
                        + "LEFT JOIN FETCH i.servicio s "
                        + "ORDER BY a.idAlumno DESC";
            
            TypedQuery<Alumno> query = em.createQuery(jpql, Alumno.class);
            resultado = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
        return resultado;
    }
}