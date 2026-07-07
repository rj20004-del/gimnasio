/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.edu.Dao;

import com.ues.edu.modelo.Inscripcion;
import com.ues.edu.modelo.Pago;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class PagoDao {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("proyecto");

    public List<Pago> listar() {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                    "SELECT p FROM Pago p JOIN FETCH p.inscripcion ORDER BY p.idPago DESC",
                    Pago.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public void guardar(Pago pago, Integer idInscripcion) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Inscripcion inscripcion = em.find(Inscripcion.class, idInscripcion);

            if (inscripcion == null) {
                throw new RuntimeException("La inscripción seleccionada no existe");
            }

            pago.setInscripcion(inscripcion);
            em.persist(pago);

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public void actualizar(Pago pago, Integer idInscripcion) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Pago pagoExistente = em.find(Pago.class, pago.getIdPago());

            if (pagoExistente != null) {
                Inscripcion inscripcion = em.find(Inscripcion.class, idInscripcion);

                if (inscripcion == null) {
                    throw new RuntimeException("La inscripción seleccionada no existe");
                }

                pagoExistente.setInscripcion(inscripcion);
                pagoExistente.setMonto(pago.getMonto());
                pagoExistente.setFechaPago(pago.getFechaPago());
                pagoExistente.setMetodoPago(pago.getMetodoPago());
                pagoExistente.setEstadoPago(pago.isEstadoPago());

                em.merge(pagoExistente);
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public void eliminar(int idPago) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Pago pago = em.find(Pago.class, idPago);

            if (pago != null) {
                em.remove(pago);
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}