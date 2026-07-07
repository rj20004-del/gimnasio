/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ues.edu.services;

import com.ues.edu.Dao.PagoDao;
import com.ues.edu.modelo.Pago;
import java.util.List;

/**
 *
 * @author kikej
 */


public class PagoServiceImpl {

    private PagoDao dao = new PagoDao();

    public List<Pago> listar() {
        return dao.listar();
    }

    public void guardar(Pago pago, Integer idInscripcion) {
        dao.guardar(pago, idInscripcion);
    }

    public void actualizar(Pago pago, Integer idInscripcion) {
        dao.actualizar(pago, idInscripcion);
    }

    public void eliminar(int idPago) {
        dao.eliminar(idPago);
    }
}