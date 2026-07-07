/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.ues.edu.controlador;

import com.google.gson.Gson;
import com.ues.edu.modelo.Pago;
import com.ues.edu.services.PagoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author kikej
 */
@WebServlet(name = "PagoServlet", urlPatterns = {"/PagoServlet"})
public class PagoServlet extends HttpServlet {

    private PagoServiceImpl service = new PagoServiceImpl();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Pago> pagos = service.listar();

            List<Map<String, Object>> lista = new ArrayList<>();

            for (Pago p : pagos) {
                Map<String, Object> item = new HashMap<>();

                item.put("idPago", p.getIdPago());
                item.put("idInscripcion", p.getInscripcion() != null ? p.getInscripcion().getIdInscripcion() : null);
                item.put("monto", p.getMonto());
                item.put("fechaPago", p.getFechaPago() != null ? p.getFechaPago().toString() : "");
                item.put("metodoPago", p.getMetodoPago());
                item.put("estadoPago", p.isEstadoPago());

                lista.add(item);
            }

            responderJson(response, lista);

        } catch (Exception e) {
            e.printStackTrace();
            responderMensaje(response, "Error al listar pagos: " + e.getMessage());
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Map<String, Object> datos = gson.fromJson(request.getReader(), Map.class);

            Pago pago = construirPago(datos);
            Integer idInscripcion = obtenerEntero(datos.get("idInscripcion"));

            String validacion = validarPago(pago, idInscripcion);

            if (validacion != null) {
                responderMensaje(response, validacion);
                return;
            }

            service.guardar(pago, idInscripcion);

            responderMensaje(response, "Pago guardado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            responderMensaje(response, "Error al guardar pago: " + e.getMessage());
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Map<String, Object> datos = gson.fromJson(request.getReader(), Map.class);

            Pago pago = construirPago(datos);

            Integer idPago = obtenerEntero(datos.get("idPago"));
            Integer idInscripcion = obtenerEntero(datos.get("idInscripcion"));

            pago.setIdPago(idPago);

            if (pago.getIdPago() == null) {
                responderMensaje(response, "El ID del pago es obligatorio");
                return;
            }

            String validacion = validarPago(pago, idInscripcion);

            if (validacion != null) {
                responderMensaje(response, validacion);
                return;
            }

            service.actualizar(pago, idInscripcion);

            responderMensaje(response, "Pago actualizado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            responderMensaje(response, "Error al actualizar pago: " + e.getMessage());
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String id = request.getParameter("idPago");

            if (id == null || id.trim().isEmpty()) {
                responderMensaje(response, "El ID del pago es obligatorio");
                return;
            }

            service.eliminar(Integer.parseInt(id));

            responderMensaje(response, "Pago eliminado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            responderMensaje(response, "Error al eliminar pago: " + e.getMessage());
        }
    }

    private Pago construirPago(Map<String, Object> datos) {
        Pago pago = new Pago();

        Object montoObj = datos.get("monto");
        if (montoObj != null && !montoObj.toString().trim().isEmpty()) {
            pago.setMonto(new BigDecimal(montoObj.toString()));
        }

        Object fechaObj = datos.get("fechaPago");
        if (fechaObj != null && !fechaObj.toString().trim().isEmpty()) {
            pago.setFechaPago(LocalDate.parse(fechaObj.toString()));
        }

        pago.setMetodoPago((String) datos.get("metodoPago"));

        Object estadoObj = datos.get("estadoPago");
        pago.setEstadoPago(estadoObj != null && Boolean.parseBoolean(estadoObj.toString()));

        return pago;
    }

    private Integer obtenerEntero(Object valor) {
        if (valor == null) {
            return null;
        }

        if (valor instanceof Double) {
            return ((Double) valor).intValue();
        }

        return Integer.parseInt(valor.toString());
    }

    private String validarPago(Pago pago, Integer idInscripcion) {
        if (pago == null) {
            return "Los datos del pago son obligatorios";
        }

        if (idInscripcion == null) {
            return "Debe ingresar la inscripción del pago";
        }

        if (pago.getMonto() == null) {
            return "El monto no puede estar vacío";
        }

        if (pago.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            return "El monto debe ser mayor a cero";
        }

        if (pago.getMetodoPago() == null || pago.getMetodoPago().trim().isEmpty()) {
            return "El método de pago no puede estar vacío";
        }

        if (pago.getMetodoPago().length() > 50) {
            return "El método de pago no puede tener más de 50 caracteres";
        }

        return null;
    }

    private void responderJson(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(data));
    }

    private void responderMensaje(HttpServletResponse response, String mensaje) throws IOException {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", mensaje);
        responderJson(response, respuesta);
    }
}